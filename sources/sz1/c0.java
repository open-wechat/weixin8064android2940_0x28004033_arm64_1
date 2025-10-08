package sz1;

import android.text.TextPaint;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.span.x0;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class c0 extends x0 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f359790d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f359791e;

    /* renamed from: f, reason: collision with root package name */
    public final String f359792f;

    /* renamed from: g, reason: collision with root package name */
    public final b0 f359793g;

    public c0(String str, int i16, int i17, boolean z16, b0 b0Var) {
        super(i16, i17);
        this.f359790d = true;
        this.f359791e = true;
        this.f359792f = "";
        this.f359791e = z16;
        this.f359792f = str;
        this.f359793g = b0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) {
        b0 b0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/facedetectaction/ui/FaceTextClickSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f359790d && (b0Var = this.f359793g) != null) {
            b0Var.a(this.f359792f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/facedetectaction/ui/FaceTextClickSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0
    public void setColor(int i16, int i17) {
        super.setColor(i16, i17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        if (this.f359791e) {
            oj.o0(textPaint, 0.8f);
        }
    }
}
