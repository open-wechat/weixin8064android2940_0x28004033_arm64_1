package ml0;

import com.google.android.gms.auth.api.accounttransfer.AccountTransferStatusCodes;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Random;

/* loaded from: classes11.dex */
public class e implements qi.e {

    /* renamed from: b */
    public static e f305755b;

    /* renamed from: c */
    public static final boolean f305756c;

    /* renamed from: a */
    public final Random f305757a = new Random();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0013  */
    static {
        /*
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r0 = tq4.lf.f366630k
            if (r0 != 0) goto L13
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.G()
            java.lang.String r1 = "clicfg_report_frame"
            r2 = 0
            boolean r0 = r0.i(r1, r2)
            if (r0 == 0) goto L14
        L13:
            r2 = 1
        L14:
            ml0.e.f305756c = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ml0.e.<clinit>():void");
    }

    @Override // qi.e
    public void a(String str, long[] jArr, int[] iArr, int[] iArr2, float f16, float f17, float f18) {
        if (this.f305757a.nextInt(3000) == 0) {
            int i16 = vi.d.e(a3.f181960a).f381907d;
            ql3.f fVar = ql3.f.INSTANCE;
            Object[] objArr = new Object[6];
            objArr[0] = Integer.valueOf(Math.round(100.0f * f16));
            objArr[1] = str;
            objArr[2] = 11;
            objArr[3] = Integer.valueOf(i16);
            objArr[4] = Integer.valueOf(Math.round(f18));
            StringBuilder sb6 = new StringBuilder("{");
            StringBuilder sb7 = new StringBuilder();
            sb7.append('{');
            for (ri.h hVar : ri.h.values()) {
                sb7.append('(');
                sb7.append(hVar.name());
                sb7.append("_LEVEL=");
                sb7.append(iArr[hVar.ordinal()]);
                sb7.append(" ");
                sb7.append(hVar.name());
                sb7.append("_SUM=");
                sb7.append(iArr2[hVar.ordinal()]);
                sb7.append("); ");
            }
            sb7.setLength(sb7.length() - 2);
            sb7.append("}");
            sb6.append(sb7.toString());
            sb6.append("; ");
            StringBuilder sb8 = new StringBuilder();
            sb8.append('{');
            for (ri.i iVar : ri.i.values()) {
                sb8.append(iVar.name());
                sb8.append('=');
                sb8.append(jArr[iVar.ordinal()]);
                sb8.append("; ");
            }
            sb8.setLength(sb8.length() - 2);
            sb8.append("}");
            sb6.append(sb8.toString());
            sb6.append("; avgDroppedFrame=");
            sb6.append(f16);
            sb6.append("; avgRefreshRate=");
            sb6.append(Math.round(f17));
            sb6.append("; avgFPS=");
            sb6.append(f18);
            sb6.append('}');
            objArr[5] = sb6.toString();
            fVar.c(AccountTransferStatusCodes.INVALID_REQUEST, objArr);
        }
    }

    @Override // qi.e
    public boolean b() {
        return true;
    }

    @Override // qi.e
    public int c() {
        return 5000;
    }

    @Override // qi.e
    public int d() {
        return 0;
    }

    @Override // qi.e
    public String getName() {
        return null;
    }
}
