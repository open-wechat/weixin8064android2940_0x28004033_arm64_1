package e55;

import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;

/* loaded from: classes12.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CustomTextView f218735d;

    public d(CustomTextView customTextView) {
        this.f218735d = customTextView;
    }

    @Override // java.lang.Runnable
    public void run() {
        float[] fArr = CustomTextView.f198182h2;
        this.f218735d.getTextServicesManagerForUser();
    }
}
