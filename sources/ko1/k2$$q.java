package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final /* synthetic */ class k2$$q implements e5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CleanChattingBaseUI f292163a;

    public /* synthetic */ k2$$q(CleanChattingBaseUI cleanChattingBaseUI) {
        this.f292163a = cleanChattingBaseUI;
    }

    public final void a(int[] iArr, long[] jArr) {
        long[] jArr2 = CleanChattingBaseUI.H;
        CleanChattingBaseUI cleanChattingBaseUI = this.f292163a;
        cleanChattingBaseUI.getClass();
        HashSet hashSet = new HashSet();
        int[] iArr2 = cleanChattingBaseUI.G;
        int i16 = iArr2[0];
        int i17 = iArr[0];
        if (i16 != i17) {
            cleanChattingBaseUI.f90323y = i17;
            cleanChattingBaseUI.E = true;
            hashSet.add(0);
        }
        int i18 = iArr[1];
        long j16 = (i18 < 0 || i18 >= 4) ? -2L : CleanChattingBaseUI.H[i18];
        if (j16 != cleanChattingBaseUI.f90321w) {
            cleanChattingBaseUI.f90321w = j16;
            cleanChattingBaseUI.D = true;
            hashSet.add(1);
        }
        if (j16 == -1 && !Arrays.equals(jArr, cleanChattingBaseUI.f90322x)) {
            cleanChattingBaseUI.f90322x = jArr;
            cleanChattingBaseUI.D = true;
            hashSet.add(1);
        }
        int i19 = iArr2[2];
        int i26 = iArr[2];
        if (i19 != i26) {
            cleanChattingBaseUI.f90320v = i26;
            if (cleanChattingBaseUI.T6()) {
                cleanChattingBaseUI.B = cleanChattingBaseUI.f90320v > 2;
            } else {
                cleanChattingBaseUI.B = cleanChattingBaseUI.f90320v > 3;
            }
            cleanChattingBaseUI.C = true;
            hashSet.add(2);
        }
        int i27 = iArr2[3];
        int i28 = iArr[3];
        if (i27 != i28) {
            if (i28 == 1) {
                cleanChattingBaseUI.f90324z = Boolean.TRUE;
            } else if (i28 == 2) {
                cleanChattingBaseUI.f90324z = Boolean.FALSE;
            } else {
                cleanChattingBaseUI.f90324z = null;
            }
            hashSet.add(3);
        }
        int i29 = iArr2[4];
        int i36 = iArr[4];
        if (i29 != i36) {
            cleanChattingBaseUI.A = i36;
            hashSet.add(4);
        }
        if (hashSet.isEmpty()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingBaseUI", "NewFilter changed: " + hashSet, null);
        int[] iArr3 = new int[hashSet.size()];
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            iArr3[0] = ((Integer) it.next()).intValue();
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        cleanChattingBaseUI.U6(iArr3);
    }
}
