package xh3;

import android.database.Cursor;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes13.dex */
public final class v {

    /* renamed from: b */
    public static boolean f423898b;

    /* renamed from: c */
    public static boolean f423899c;

    /* renamed from: f */
    public static di5.a f423902f;

    /* renamed from: a */
    public static final v f423897a = new v();

    /* renamed from: d */
    public static final ArrayList f423900d = new ArrayList();

    /* renamed from: e */
    public static final pj0.o f423901e = new pj0.o(new qj0.g(new qj0.b(5, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "videoMixTask"));

    public static final void a(v vVar, int i16, String taskId, boolean z16, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        vVar.getClass();
        m2.j("MicroMsg.mix_background.VideoMixHandler", "taskId:" + taskId + ", success:" + z16 + ", model:" + captureDataManager$CaptureVideoNormalModel, null);
        if (z16) {
            n nVar = n.f423880a;
            kotlin.jvm.internal.o.g(taskId, "taskId");
            h hVar = n.f423881b;
            g gVarX0 = hVar.x0(taskId);
            if (gVarX0 != null) {
                gVarX0.field_status = 2;
                hVar.G0(taskId, gVarX0);
            }
        } else {
            n nVar2 = n.f423880a;
            kotlin.jvm.internal.o.g(taskId, "taskId");
            h hVar2 = n.f423881b;
            g gVarX02 = hVar2.x0(taskId);
            if (gVarX02 != null) {
                gVarX02.field_status = 3;
                hVar2.G0(taskId, gVarX02);
            }
        }
        if (captureDataManager$CaptureVideoNormalModel != null) {
            e.f423829a.a(i16, taskId, z16, captureDataManager$CaptureVideoNormalModel);
            return;
        }
        e eVar = e.f423829a;
        Boolean bool = Boolean.FALSE;
        eVar.a(i16, taskId, z16, new CaptureDataManager$CaptureVideoNormalModel(bool, "", "", 0L, bool, new RecordMediaReportInfo()));
    }

    public final boolean b() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        g gVar;
        n nVar = n.f423880a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        h hVar = n.f423881b;
        hVar.getClass();
        String str = String.format("select * from %s where %s not in (%d, %d) and %s > %d - %s order by %s asc limit 1", Arrays.copyOf(new Object[]{h.f423862f, "status", 2, 3, "timeStamp", Long.valueOf(jCurrentTimeMillis), "expiredTime", "timeStamp"}, 8));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Cursor cursorRawQuery = hVar.rawQuery(str, new String[0]);
        if (cursorRawQuery != null) {
            try {
                if (cursorRawQuery.moveToFirst()) {
                    gVar = new g();
                    gVar.convertFrom(cursorRawQuery);
                    ai5.b.a(cursorRawQuery, null);
                } else {
                    ai5.b.a(cursorRawQuery, null);
                    gVar = null;
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    ai5.b.a(cursorRawQuery, th6);
                    throw th7;
                }
            }
        } else {
            gVar = null;
        }
        if (gVar == null) {
            return false;
        }
        f423897a.c(gVar, null);
        return true;
    }

    public final boolean c(g gVar, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        if (gVar != null) {
            m2.j("MicroMsg.mix_background.VideoMixHandler", "start background mix, taskId:" + gVar.field_taskId + ", reyTime:" + gVar.field_mixRetryTime, null);
            f423901e.b(new q(gVar, captureDataManager$CaptureVideoNormalModel), new t());
        }
        return true;
    }
}
