package rs4;

import android.os.AsyncTask;
import com.tencent.mm.network.f2;
import com.tencent.mm.pointers.PInt;
import java.io.IOException;
import java.util.Objects;
import wq4.hg3;

/* loaded from: classes11.dex */
public class y extends AsyncTask {

    /* renamed from: a */
    public f2 f349365a = null;

    /* renamed from: b */
    public int f349366b = 200;

    /* renamed from: c */
    public final PInt f349367c = new PInt();

    /* renamed from: d */
    public final String f349368d;

    /* renamed from: e */
    public final ps4.b f349369e;

    /* renamed from: f */
    public final /* synthetic */ z f349370f;

    public y(z zVar, String str, ps4.b bVar) {
        this.f349370f = zVar;
        this.f349368d = null;
        this.f349369e = null;
        this.f349368d = str;
        this.f349369e = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:247:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0251 A[PHI: r0
  0x0251: PHI (r0v18 com.tencent.mm.network.f2) = (r0v24 com.tencent.mm.network.f2), (r0v52 com.tencent.mm.network.f2) binds: [B:254:0x024f, B:193:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0232 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x026d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0242 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x025d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:309:? A[SYNTHETIC] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object doInBackground(java.lang.Object[] r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 674
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rs4.y.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.os.AsyncTask
    public void onCancelled() throws IOException {
        f2 f2Var = this.f349365a;
        if (f2Var != null) {
            f2Var.disconnect();
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        hg3 hg3Var = (hg3) obj;
        PInt pInt = this.f349367c;
        int i16 = pInt.value;
        Objects.toString(hg3Var);
        this.f349369e.d(this.f349366b, pInt.value, hg3Var);
    }
}
