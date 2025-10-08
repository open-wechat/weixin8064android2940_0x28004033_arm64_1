package ki3;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.vp;

/* loaded from: classes12.dex */
public final class m extends a implements View.OnClickListener {

    /* renamed from: f */
    public final ViewGroup f290128f;

    /* renamed from: g */
    public final EditorInputView f290129g;

    /* renamed from: h */
    public final ImageView f290130h;

    /* renamed from: i */
    public final vp f290131i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ViewGroup parent, ui3.z status, EditorInputView inputPanel) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(inputPanel, "inputPanel");
        this.f290128f = parent;
        this.f290129g = inputPanel;
        View viewFindViewById = parent.findViewById(R.id.d7p);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f290130h = imageView;
        this.f290131i = new vp();
        imageView.setImageDrawable(gk.e(parent.getContext(), R.raw.icons_filled_text, -1));
        imageView.setOnClickListener(this);
        inputPanel.setConfirmBtnBg(R.drawable.b47);
        inputPanel.setOnVisibleChangeCallback(new k(status));
        inputPanel.setTextCallback(new l(this, status));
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

    public final void A(Integer num, Integer num2) {
        View confirm = this.f290129g.getConfirm();
        if (num != null && num.intValue() != 0) {
            confirm.setBackgroundResource(num.intValue());
        }
        if (num2 == null || num2.intValue() == 0 || !(confirm instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) confirm;
        Context context = textView.getContext();
        int iIntValue = num2.intValue();
        Object obj = u3.j.f369215a;
        textView.setTextColor(u3.f.a(context, iIntValue));
    }

    public final void B(byte[] transResult, int i16, int i17, String str) {
        EditorInputView editorInputView = this.f290129g;
        kotlin.jvm.internal.o.g(transResult, "transResult");
        try {
            vp vpVar = new vp();
            try {
                vpVar.parseFrom(transResult);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                vpVar = null;
            }
            if (vpVar != null) {
                vp vpVar2 = this.f290131i;
                vpVar2.f412716h = vpVar.f412716h;
                vpVar2.f412712d = vpVar.f412712d;
                vpVar2.f412713e = vpVar.f412713e;
                vpVar2.f412714f = vpVar.f412714f;
                editorInputView.mode = 2;
                editorInputView.setShow(true);
                editorInputView.setTypeFace(str);
                editorInputView.e(vpVar.f412712d.i(), i16, i17);
            }
        } catch (IOException e17) {
            int i18 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.EditAddTextPlugin", e17, "", new Object[0]);
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorInputView editorInputView = this.f290129g;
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
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditAddTextPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorInputView editorInputView = this.f290129g;
        editorInputView.mode = 0;
        editorInputView.setShow(true);
        int[] iArr = EditorInputView.N;
        editorInputView.e("", EditorInputView.P, 0);
        yi3.h hVar = yi3.h.f437076a;
        yi3.h.c(hVar, "KEY_CLICK_TEXT_COUNT_INT", 0, 2, null);
        hVar.b(5);
        hVar.d(8);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditAddTextPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290130h.setVisibility(i16);
    }

    public final void z(CharSequence charSequence, int i16, int i17, String str) {
        EditorInputView editorInputView = this.f290129g;
        editorInputView.mode = 0;
        editorInputView.setShow(true);
        editorInputView.setTypeFace(str);
        editorInputView.e(charSequence, i16, i17);
    }
}
