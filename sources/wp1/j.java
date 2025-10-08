package wp1;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f394186d;

    /* renamed from: e */
    public final /* synthetic */ s f394187e;

    public j(s sVar, boolean z16) {
        this.f394187e = sVar;
        this.f394186d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f394187e;
        RecyclerView recyclerViewI = sVar.i();
        if (recyclerViewI == null) {
            return;
        }
        for (int i16 = 0; i16 < recyclerViewI.getChildCount(); i16++) {
            View childAt = recyclerViewI.getChildAt(i16);
            d dVarA = t.a(childAt);
            if (dVarA != null) {
                WXRTEditText wXRTEditText = dVarA.f394175a;
                if (wXRTEditText == null) {
                    WXRTEditText wXRTEditText2 = dVarA.f394176b;
                    if (wXRTEditText2 != null && dVarA.f394177c != null) {
                        sVar.D((LinearLayout) childAt.findViewById(R.id.kmx), (LinearLayout) childAt.findViewById(R.id.kn7), (LinearLayout) childAt.findViewById(R.id.kn1), wXRTEditText2.getPosInDataList());
                    }
                } else if (this.f394186d) {
                    wXRTEditText.postInvalidate();
                }
            }
        }
    }
}
