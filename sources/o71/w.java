package o71;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareElfFile;

/* loaded from: classes15.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public int[] f317046a = {1, 1, 1, 1};

    public w(k kVar) {
    }

    public int a(boolean z16, int i16) {
        return (z16 ? ShareElfFile.SectionHeader.SHF_MASKPROC : 0) | i16;
    }

    public boolean b(int[] iArr, boolean z16) {
        int i16 = z16 ? 268435455 : -1;
        int length = this.f317046a.length - iArr.length;
        int i17 = length;
        boolean z17 = true;
        while (true) {
            int[] iArr2 = this.f317046a;
            if (i17 >= iArr2.length) {
                return z17;
            }
            z17 &= (iArr2[i17] & i16) == (iArr[i17 - length] & i16);
            i17++;
        }
    }

    public void c(boolean z16, int i16) {
        int iA = a(z16, i16);
        m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "request setMostRecentState [" + z16 + "," + i16 + "], lastState=" + this.f317046a[3] + ", newState=" + iA, null);
        int[] iArr = this.f317046a;
        int i17 = iArr[3];
        if (i17 == iA) {
            return;
        }
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = i17;
        iArr[3] = iA;
        m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "new MostRecentState [" + this.f317046a[0] + "," + this.f317046a[1] + "," + this.f317046a[2] + "," + this.f317046a[3] + "]", null);
    }
}
