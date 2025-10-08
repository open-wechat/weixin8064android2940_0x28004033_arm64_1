package k55;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.ok;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes12.dex */
public final class k implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f286463a;

    public k(m mVar) {
        this.f286463a = mVar;
    }

    @Override // k55.u
    public void a(View v16, t item, String curSelect) {
        int offsetToLeftOf;
        int offsetToRightOf;
        int length;
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(curSelect, "curSelect");
        m mVar = this.f286463a;
        mVar.getClass();
        int i16 = item.f286518b;
        k0 k0Var = mVar.f286496a;
        if (i16 != 1) {
            switch (i16) {
                case R.id.selectAll:
                    k0Var.k();
                    TextView textView = k0Var.f286472h;
                    k0Var.m(0, textView.getText().length());
                    k0Var.f286488x = false;
                    textView.post(new l(mVar));
                    textView.setCursorVisible(false);
                    break;
                case R.id.cut:
                    Object systemService = k0Var.f286471g.getSystemService("clipboard");
                    kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                    v vVar = k0Var.f286470f;
                    String str = vVar.f286522c;
                    ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str, str));
                    k0Var.l();
                    k0Var.k();
                    TextView textView2 = k0Var.f286472h;
                    CharSequence text = textView2.getText();
                    Editable editable = text instanceof Editable ? (Editable) text : null;
                    if (editable != null) {
                        int i17 = vVar.f286520a;
                        int i18 = vVar.f286521b;
                        if (i18 >= i17 && i17 <= (length = editable.length()) && i18 <= length && i17 >= 0 && i18 >= 0) {
                            editable.delete(i17, i18);
                        }
                    }
                    Context context = k0Var.f286471g;
                    try {
                        Toast.makeText(context, context.getResources().getString(com.tencent.mm.R.string.gui), 0).show();
                    } catch (Throwable th6) {
                        kk.d("EditHelper.OperateWindow", th6, "show toast err", new Object[0]);
                    }
                    textView2.setCursorVisible(true);
                    break;
                case R.id.copy:
                    Object systemService2 = k0Var.f286471g.getSystemService("clipboard");
                    kotlin.jvm.internal.o.e(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                    String str2 = k0Var.f286470f.f286522c;
                    ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText(str2, str2));
                    k0Var.l();
                    k0Var.k();
                    boolean z16 = ok.f196327a;
                    String str3 = Build.MANUFACTURER;
                    if (!(!TextUtils.isEmpty(str3) && str3.equalsIgnoreCase("samsung")) || Build.VERSION.SDK_INT <= 32) {
                        Context context2 = k0Var.f286471g;
                        try {
                            Toast.makeText(context2, context2.getResources().getString(com.tencent.mm.R.string.guh), 0).show();
                        } catch (Throwable th7) {
                            kk.d("EditHelper.OperateWindow", th7, "show toast err", new Object[0]);
                        }
                    }
                    TextView textView3 = k0Var.f286472h;
                    textView3.setCursorVisible(true);
                    Selection.setSelection(textView3.getEditableText(), textView3.getSelectionEnd());
                    break;
                case R.id.paste:
                    k0Var.f286472h.onTextContextMenuItem(R.id.paste);
                    TextView textView4 = k0Var.f286472h;
                    textView4.setCursorVisible(true);
                    k0Var.P = textView4.getSelectionStart();
                    break;
                default:
                    k0Var.f286472h.setCursorVisible(true);
                    break;
            }
        } else {
            k0Var.k();
            TextView textView5 = k0Var.f286472h;
            int selectionStart = textView5.getSelectionStart();
            if (selectionStart > 0) {
                try {
                    offsetToLeftOf = textView5.getLayout().getOffsetToLeftOf(selectionStart);
                } catch (Throwable unused) {
                    offsetToLeftOf = selectionStart - 1;
                }
                k0Var.m(offsetToLeftOf, selectionStart);
            } else {
                try {
                    offsetToRightOf = textView5.getLayout().getOffsetToRightOf(selectionStart);
                } catch (Throwable unused2) {
                    offsetToRightOf = selectionStart + 1;
                }
                k0Var.m(selectionStart, offsetToRightOf);
            }
            k0Var.f286488x = false;
            k0Var.n(k0Var.f286466b);
            k0Var.n(k0Var.f286467c);
            k0Var.p(k0Var.g());
            textView5.setCursorVisible(false);
        }
        if (((HashMap) k0Var.H).containsKey(Integer.valueOf(i16))) {
            TextView textView6 = k0Var.f286472h;
            textView6.onTextContextMenuItem(i16);
            k0Var.l();
            k0Var.k();
            textView6.setCursorVisible(true);
        }
        u uVar = k0Var.f286483s;
        if (uVar != null) {
            uVar.a(v16, item, curSelect);
        }
    }

    @Override // k55.u
    public void b(List items, int i16) {
        kotlin.jvm.internal.o.g(items, "items");
    }
}
