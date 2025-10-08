package e55;

import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.cedit.edit.AdaptEditText;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;

/* loaded from: classes12.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CustomTextView f218712d;

    public c(CustomTextView customTextView) {
        this.f218712d = customTextView;
    }

    @Override // java.lang.Runnable
    public void run() {
        CustomTextView customTextView = this.f218712d;
        boolean zQ = customTextView.Q();
        m2.j("cmEdit.CMTextView", "checkInitAdaptEdt isNeedReuseMenuItems:" + zQ, null);
        if (zQ) {
            boolean zIsAttachedToWindow = customTextView.isAttachedToWindow();
            m2.j("cmEdit.CMTextView", "checkInitAdaptEdt isWindowAttached:" + zIsAttachedToWindow, null);
            if (zIsAttachedToWindow) {
                m2.j("cmEdit.CMTextView", "checkInitAdaptEdt mIsInitAdapt:" + customTextView.f198194d2, null);
                if (customTextView.f198194d2) {
                    return;
                }
                customTextView.f198194d2 = true;
                try {
                    AdaptEditText adaptEditText = new AdaptEditText(customTextView.getContext());
                    if (customTextView.getParent() instanceof ViewGroup) {
                        ((ViewGroup) customTextView.getParent()).addView(adaptEditText);
                        adaptEditText.setVisibility(8);
                        customTextView.setAdaptText(adaptEditText);
                    }
                } catch (Throwable th6) {
                    boolean z16 = x8.f182599a;
                    m2.e("cmEdit.CMTextView", "initAdapt err:%s", c4.c(th6));
                    d55.b.a(7);
                }
            }
        }
    }
}
