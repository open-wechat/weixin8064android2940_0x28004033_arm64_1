package c72;

import android.content.Context;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import md2.k4;
import wq4.qe0;
import wq4.ux3;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class u1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f20166d;

    public u1(b2 b2Var) {
        this.f20166d = b2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Editable text;
        Context context;
        LinkedList linkedList;
        ve0 ve0Var;
        Window window;
        View decorView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerTextOptionWidget$editClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b2 b2Var = this.f20166d;
        l2 l2VarY3 = b2Var.f19999a.Y3();
        l2VarY3.getClass();
        String string = null;
        com.tencent.mm.sdk.platformtools.m2.j(l2VarY3.f20098b, "editClickListener".concat(" hidePanel"), null);
        LiveBottomSheetPanel liveBottomSheetPanel = l2VarY3.f20100d;
        if (liveBottomSheetPanel != null) {
            LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
        }
        l2VarY3.f20097a.f20183v = false;
        x xVar = b2Var.f19999a;
        ux3 ux3Var = xVar.f20179r;
        String string2 = ux3Var != null ? ux3Var.getString(0) : null;
        boolean z16 = !(string2 == null || string2.length() == 0);
        String str = b2Var.f20000b;
        com.tencent.mm.sdk.platformtools.m2.j(str, "editClickListener isMaasSticker:" + z16, null);
        if (z16) {
            y0 y0VarU3 = xVar.U3();
            View view2 = y0VarU3.f20197e;
            if (view2 != null) {
                k4.f304092a.Q2(view2);
            }
            x xVar2 = y0VarU3.f20193a;
            MMActivity mMActivityA3 = xVar2.A3();
            if (mMActivityA3 != null && (window = mMActivityA3.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                decorView.post(new p0(y0VarU3));
            }
            View viewInflate = LayoutInflater.from(xVar2.B3()).inflate(R.layout.deg, (ViewGroup) null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            y0VarU3.f20197e = viewGroup;
            y0VarU3.f20198f = (EditText) viewGroup.findViewById(R.id.q8k);
            View view3 = y0VarU3.f20197e;
            y0VarU3.f20199g = view3 != null ? view3.findViewById(R.id.cpe) : null;
            View view4 = y0VarU3.f20197e;
            View viewFindViewById = view4 != null ? view4.findViewById(R.id.jpp) : null;
            y0VarU3.f20200h = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new u0(y0VarU3));
            }
            View view5 = y0VarU3.f20197e;
            View viewFindViewById2 = view5 != null ? view5.findViewById(R.id.asv) : null;
            y0VarU3.f20201i = viewFindViewById2;
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(new w0(y0VarU3));
            }
            ViewGroup viewGroup2 = xVar2.f20184w;
            if (viewGroup2 != null) {
                viewGroup2.addView(y0VarU3.f20197e, new ViewGroup.LayoutParams(-1, -1));
            }
            View view6 = xVar2.V3().f20007i;
            if (view6 != null) {
                view6.bringToFront();
            }
            EditText editText = y0VarU3.f20198f;
            qe0 qe0Var = xVar2.f20178q;
            String str2 = (qe0Var == null || (linkedList = qe0Var.f408220d) == null || (ve0Var = (ve0) ph5.n0.X(linkedList)) == null) ? null : ve0Var.f412439n;
            String strSubstring = str2 != null ? str2 : "";
            int length = strSubstring.length();
            int i16 = y0VarU3.f20195c;
            if (length > i16) {
                strSubstring = strSubstring.substring(0, i16 - 1);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            }
            if (editText != null) {
                editText.requestFocus();
            }
            InputMethodManager inputMethodManager = (InputMethodManager) ((editText == null || (context = editText.getContext()) == null) ? null : context.getSystemService("input_method"));
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editText, 0);
            }
            k4 k4Var = k4.f304092a;
            int i17 = y0VarU3.f20195c;
            k4Var.Y2(editText, null, i17, i17, false, o3.MODE_CHINESE_AS_1, new s0(y0VarU3, editText));
            if (editText != null) {
                editText.setText(strSubstring);
            }
            if (editText != null) {
                Editable text2 = editText.getText();
                editText.setSelection(text2 != null ? text2.length() : 0);
            }
            y0.e(editText, y0VarU3);
            View view7 = y0VarU3.f20200h;
            if (view7 != null) {
                if (editText != null && (text = editText.getText()) != null) {
                    string = text.toString();
                }
                view7.setEnabled(!(string == null || string.length() == 0));
            }
        } else {
            h0 h0VarT3 = xVar.T3();
            View view8 = h0VarT3.f20066d;
            if (view8 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view8, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerEditorWidget", "showStickerInput", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerEditorWidget", "showStickerInput", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view9 = h0VarT3.f20066d;
            if (view9 != null) {
                view9.bringToFront();
            }
            e80.a1 a1Var = h0VarT3.f20065c;
            if (a1Var != null) {
                ((StickerEditorContainer) a1Var).j(true, 17.0f);
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "".concat(" hide"), null);
            View view10 = b2Var.f20007i;
            if (view10 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view10, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerTextOptionWidget", "hide", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view10.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view10, "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerTextOptionWidget", "hide", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerTextOptionWidget$editClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
