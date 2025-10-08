package nz1;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectConfirmUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class n extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceDetectConfirmUI f315567d;

    public n(FaceDetectConfirmUI faceDetectConfirmUI) {
        this.f315567d = faceDetectConfirmUI;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI$8", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        a.h(this, "com/tencent/mm/plugin/facedetect/ui/FaceDetectConfirmUI$8", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f315567d.getResources().getColor(R.color.f36137vo));
    }
}
