package tw4;

import android.view.ViewGroup;
import com.tencent.mm.ui.base.VerticalScrollBar;

/* loaded from: classes12.dex */
public class n9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f367738d;

    /* renamed from: e */
    public final /* synthetic */ int f367739e;

    /* renamed from: f */
    public final /* synthetic */ VerticalScrollBar f367740f;

    public n9(VerticalScrollBar verticalScrollBar, int i16, int i17) {
        this.f367740f = verticalScrollBar;
        this.f367738d = i16;
        this.f367739e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        VerticalScrollBar verticalScrollBar = this.f367740f;
        String[] strArr = verticalScrollBar.f186110f;
        if (strArr.length <= 0) {
            return;
        }
        int iMeasureText = strArr[strArr.length + (-1)] != null ? (int) verticalScrollBar.f186119r.measureText(strArr[strArr.length - 1]) : 0;
        int iB = is4.a.b(verticalScrollBar.getContext(), 16) + iMeasureText;
        int length = (int) (verticalScrollBar.f186110f.length * verticalScrollBar.f186112h * verticalScrollBar.f186108d);
        Integer numValueOf = Integer.valueOf(length);
        int i16 = this.f367738d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VerticalScrollBar", "onDraw newHeight:%s, viewHeight:%s, alphabetWidth:%s, newWidth:%s", numValueOf, Integer.valueOf(i16), Integer.valueOf(iMeasureText), Integer.valueOf(iB));
        if (length == 0) {
            length = i16;
        }
        int i17 = this.f367739e;
        if (iB > i17) {
            iB = i17;
        }
        ViewGroup.LayoutParams layoutParams = verticalScrollBar.getLayoutParams();
        layoutParams.width = iB;
        layoutParams.height = length;
        verticalScrollBar.setLayoutParams(layoutParams);
    }
}
