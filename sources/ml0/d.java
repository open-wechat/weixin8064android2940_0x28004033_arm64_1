package ml0;

import android.view.FrameMetrics;
import com.google.android.gms.auth.api.accounttransfer.AccountTransferStatusCodes;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Random;

/* loaded from: classes11.dex */
public class d implements qi.b {

    /* renamed from: b */
    public static d f305752b;

    /* renamed from: c */
    public static final boolean f305753c;

    /* renamed from: a */
    public final Random f305754a = new Random();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0013  */
    static {
        /*
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r0 = tq4.lf.f366630k
            if (r0 != 0) goto L13
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.G()
            java.lang.String r1 = "clicfg_report_dropframe"
            r2 = 0
            boolean r0 = r0.i(r1, r2)
            if (r0 == 0) goto L14
        L13:
            r2 = 1
        L14:
            ml0.d.f305753c = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ml0.d.<clinit>():void");
    }

    @Override // qi.c
    public void a(String str, FrameMetrics frameMetrics, float f16, float f17) {
        if (this.f305754a.nextInt(4000) == 0) {
            int i16 = vi.d.e(a3.f181960a).f381907d;
            ql3.f fVar = ql3.f.INSTANCE;
            Object[] objArr = new Object[6];
            objArr[0] = Integer.valueOf(Math.round(f16));
            objArr[1] = str;
            objArr[2] = 110;
            objArr[3] = Integer.valueOf(i16);
            objArr[4] = Integer.valueOf((int) f17);
            int i17 = ri.m.f346062w;
            StringBuilder sb6 = new StringBuilder("{unknown_delay_duration=");
            sb6.append(frameMetrics.getMetric(0));
            sb6.append("; input_handling_duration=");
            sb6.append(frameMetrics.getMetric(1));
            sb6.append("; animation_duration=");
            sb6.append(frameMetrics.getMetric(2));
            sb6.append("; layout_measure_duration=");
            sb6.append(frameMetrics.getMetric(3));
            sb6.append("; draw_duration=");
            sb6.append(frameMetrics.getMetric(4));
            sb6.append("; sync_duration=");
            sb6.append(frameMetrics.getMetric(5));
            sb6.append("; command_issue_duration=");
            sb6.append(frameMetrics.getMetric(6));
            sb6.append("; swap_buffers_duration=");
            sb6.append(frameMetrics.getMetric(7));
            sb6.append("; total_duration=");
            sb6.append(frameMetrics.getMetric(8));
            sb6.append("; first_draw_frame=");
            sb6.append(frameMetrics.getMetric(9));
            if (ri.m.f346062w >= 31) {
                sb6.append("; gpu_duration=");
                sb6.append(frameMetrics.getMetric(12));
            }
            sb6.append("}");
            objArr[5] = sb6.toString();
            fVar.c(AccountTransferStatusCodes.INVALID_REQUEST, objArr);
        }
    }
}
