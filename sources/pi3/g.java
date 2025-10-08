package pi3;

import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes12.dex */
public final class g extends ki3.a implements View.OnClickListener {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f327576f;

    /* renamed from: g, reason: collision with root package name */
    public final EditorInputView f327577g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f327578h;

    /* renamed from: i, reason: collision with root package name */
    public final String f327579i;

    /* renamed from: m, reason: collision with root package name */
    public final int f327580m;

    /* renamed from: n, reason: collision with root package name */
    public final int f327581n;

    /* renamed from: o, reason: collision with root package name */
    public final String f327582o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f327583p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ViewGroup parent, ui3.z status, EditorInputView inputPanel) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(inputPanel, "inputPanel");
        this.f327576f = parent;
        this.f327577g = inputPanel;
        oh5.g gVarA = oh5.h.a(new f(this));
        this.f327579i = "";
        this.f327580m = -1;
        this.f327581n = -1;
        this.f327582o = "";
        this.f327583p = oh5.h.a(new e(this));
        Object value = ((oh5.n) gVarA).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((WeImageView) value).setOnClickListener(this);
        inputPanel.setConfirmBtnBg(R.drawable.b47);
        inputPanel.setOnVisibleChangeCallback(new b(this));
        inputPanel.setTextCallback(new c(this));
        inputPanel.setPanelActionCallback(new d());
        Point pointB = nk.b(parent.getContext());
        float f16 = pointB.y;
        float f17 = pointB.x;
        float f18 = f16 / f17;
        float f19 = f16 / 2.18f;
        float f26 = (f17 - f19) / 2;
        if (f18 <= 1.78f) {
            inputPanel.d(f19, f26);
        } else {
            if (f18 >= 2.18f) {
                return;
            }
            inputPanel.d(f19, f26);
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorInputView editorInputView = this.f327577g;
        if (!(editorInputView.getVisibility() == 0)) {
            return false;
        }
        editorInputView.c();
        editorInputView.setShow(false);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoAddTextPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327578h = false;
        EditorInputView editorInputView = this.f327577g;
        editorInputView.mode = 0;
        editorInputView.setShow(true);
        int[] iArr = EditorInputView.N;
        editorInputView.e("", EditorInputView.P, 0);
        yi3.h hVar = yi3.h.f437076a;
        yi3.h.c(hVar, "KEY_CLICK_TEXT_COUNT_INT", 0, 2, null);
        hVar.b(5);
        hVar.d(8);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoAddTextPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
