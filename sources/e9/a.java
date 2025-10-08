package e9;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import j9.d0;
import j9.p;
import java.util.List;

/* loaded from: classes15.dex */
public final class a extends y8.b {

    /* renamed from: t */
    public static final int f219814t = d0.f("styl");

    /* renamed from: u */
    public static final int f219815u = d0.f("tbox");

    /* renamed from: m */
    public final p f219816m;

    /* renamed from: n */
    public boolean f219817n;

    /* renamed from: o */
    public int f219818o;

    /* renamed from: p */
    public int f219819p;

    /* renamed from: q */
    public String f219820q;

    /* renamed from: r */
    public float f219821r;

    /* renamed from: s */
    public int f219822s;

    public a(List list) {
        super("Tx3gDecoder");
        this.f219816m = new p();
        if (list == null || list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f219818o = 0;
            this.f219819p = -1;
            this.f219820q = "sans-serif";
            this.f219817n = false;
            this.f219821r = 0.85f;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f219818o = bArr[24];
        this.f219819p = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f219820q = "Serif".equals(new String(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i16 = bArr[25] * 20;
        this.f219822s = i16;
        boolean z16 = (bArr[0] & 32) != 0;
        this.f219817n = z16;
        if (!z16) {
            this.f219821r = 0.85f;
            return;
        }
        float f16 = ((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i16;
        this.f219821r = f16;
        this.f219821r = Math.max(0.0f, Math.min(f16, 0.95f));
    }

    public static void g(SpannableStringBuilder spannableStringBuilder, int i16, int i17, int i18, int i19, int i26) {
        if (i16 != i17) {
            int i27 = i26 | 33;
            boolean z16 = (i16 & 1) != 0;
            boolean z17 = (i16 & 2) != 0;
            if (z16) {
                if (z17) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i18, i19, i27);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i18, i19, i27);
                }
            } else if (z17) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i18, i19, i27);
            }
            boolean z18 = (i16 & 4) != 0;
            if (z18) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i18, i19, i27);
            }
            if (z18 || z16 || z17) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i18, i19, i27);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x005b  */
    @Override // y8.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public y8.d f(byte[] r21, int r22, boolean r23) throws y8.f {
        /*
            Method dump skipped, instructions count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e9.a.f(byte[], int, boolean):y8.d");
    }
}
