package t05;

import android.text.InputFilter;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMNeat7extView;
import d55.g;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import oy1.e;
import z05.d;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a */
    public static final c f360109a = new c();

    /* renamed from: b */
    public static final boolean f360110b;

    static {
        boolean z16 = false;
        if (d.f441000a != null) {
            boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_global_emoji_v2, false);
            m2.j("MicroMsg.SmileyExtension", "enableTextViewEmojiProcess %s", Boolean.valueOf(zNa));
            if (!a3.m()) {
                z16 = zNa;
            }
        }
        f360110b = z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(View view, int i16) {
        boolean zA;
        o.g(view, "view");
        if (f360110b) {
            a aVar = a.f360106a;
            view.hashCode();
            if (view instanceof EditText) {
                zA = aVar.a(((EditText) view).getInputType());
            } else if (view instanceof g) {
                zA = aVar.a(((g) view).getInputType());
            } else if (view instanceof TextView) {
                zA = aVar.a(((TextView) view).getInputType());
            } else {
                if (!(view instanceof MMNeat7extView)) {
                    m2.j("MicroMsg.EmojiProcessPreChecker", "hadInvalidInputType: unknown view type", null);
                }
                zA = false;
            }
            if (zA) {
                return;
            }
            b(view, i16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(View view, int i16) {
        o.g(view, "view");
        if (view instanceof EditText) {
            m2.j("MicroMsg.EmojiProcessTextProvider", "processViewWithoutCheck: EditText type view class name:" + view.getClass().getCanonicalName() + " hash:" + view.hashCode(), null);
            EditText editText = (EditText) view;
            if (v05.a.f377740b == null) {
                synchronized (v05.a.f377739a) {
                    if (v05.a.f377740b == null) {
                        v05.a.f377740b = new v05.a();
                    }
                }
            }
            editText.setEditableFactory(v05.a.f377740b);
            editText.addTextChangedListener(new v05.b(view, i16));
            return;
        }
        if (view instanceof g) {
            m2.j("MicroMsg.EmojiProcessTextProvider", "processViewWithoutCheck: IEditText type view class:" + view.getClass().getCanonicalName() + " hash:" + view.hashCode(), null);
            g gVar = (g) view;
            gVar.addTextChangedListener(new v05.b(gVar.view(), i16));
            return;
        }
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            textView.setFilters(new InputFilter[]{new u05.a(textView, i16)});
        } else {
            if (!(view instanceof MMNeat7extView)) {
                m2.j("MicroMsg.EmojiProcessTextProvider", "processView: unknown view type", null);
                return;
            }
            MMNeat7extView mMNeat7extView = (MMNeat7extView) view;
            TextView wrappedTextView = mMNeat7extView.getWrappedTextView();
            TextView wrappedTextView2 = mMNeat7extView.getWrappedTextView();
            o.f(wrappedTextView2, "getWrappedTextView(...)");
            wrappedTextView.setFilters(new InputFilter[]{new u05.a(wrappedTextView2, i16)});
        }
    }
}
