package ri;

import android.os.Process;
import com.tencent.matrix.trace.core.AppMethodBeat;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long[] f346002d;

    /* renamed from: e, reason: collision with root package name */
    public final long f346003e;

    /* renamed from: f, reason: collision with root package name */
    public final long f346004f;

    /* renamed from: g, reason: collision with root package name */
    public final String f346005g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f346006h;

    public b(boolean z16, String str, long[] jArr, long j16, long j17) {
        this.f346006h = z16;
        this.f346005g = str;
        this.f346003e = j16;
        this.f346002d = jArr;
        this.f346004f = j17;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, NumberFormatException {
        int[] iArrB = si.f.b(Process.myPid());
        LinkedList linkedList = new LinkedList();
        long[] jArr = this.f346002d;
        if (jArr.length > 0) {
            si.e.d(jArr, linkedList, true, this.f346004f);
            si.e.f(linkedList, 30, new a(this));
        }
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        long jC = si.e.c(linkedList, sb6, sb7);
        long j16 = this.f346003e;
        long jMax = Math.max(j16, jC);
        String strB = si.e.b(linkedList, jMax);
        Object[] objArr = new Object[1];
        long size = linkedList.size();
        StringBuilder sb8 = new StringBuilder();
        sb8.append(String.format("-\n>>>>>>>>>>>>>>>>>>>>> maybe happens Jankiness!(%sms) <<<<<<<<<<<<<<<<<<<<<\n", Long.valueOf(j16)));
        sb8.append("|* [Status]\n|*\t\tScene: ");
        String str = this.f346005g;
        sb8.append(str);
        sb8.append("\n|*\t\tForeground: ");
        sb8.append(this.f346006h);
        sb8.append("\n|*\t\tPriority: ");
        sb8.append(iArrB[0]);
        sb8.append("\tNice: ");
        sb8.append(iArrB[1]);
        sb8.append("\n|*\t\tis64BitRuntime: ");
        sb8.append(vi.d.h());
        sb8.append("\n");
        if (size > 0) {
            sb8.append("|*\t\tStackKey: ");
            sb8.append(strB);
            sb8.append("\n");
            sb8.append(sb7.toString());
        } else {
            sb8.append(String.format("AppMethodBeat is close[%s].", Boolean.valueOf(AppMethodBeat.getInstance().isAlive())));
            sb8.append("\n");
        }
        sb8.append("=========================================================================");
        objArr[0] = sb8.toString();
        vi.j.f("Matrix.EvilMethodTracer", "%s", objArr);
        try {
            ki.b bVar = (ki.b) pg.d.d().a(ki.b.class);
            if (bVar == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            vi.d.d(jSONObject, pg.d.d().f326958b);
            jSONObject.put("detail", mi.a.NORMAL);
            jSONObject.put("cost", jMax);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str);
            jSONObject.put("stack", sb6.toString());
            jSONObject.put("stackKey", strB);
            yh.d0 d0Var = new yh.d0();
            d0Var.f436677b = "Trace_EvilMethod";
            d0Var.f436679d = jSONObject;
            bVar.d(d0Var);
        } catch (JSONException e16) {
            vi.j.b("Matrix.EvilMethodTracer", "[JSONException error: %s", e16);
        }
    }
}
