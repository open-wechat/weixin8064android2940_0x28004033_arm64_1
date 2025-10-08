package r75;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class q1 implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final q1 f343074a = new q1();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f343075b = ph5.c1.k(new oh5.l("com.tencent.mm.view.x2c.X2CView", new c0("com.tencent.mm.view.x2c.X2CView", null, 20, null, 10, null)), new oh5.l("com.tencent.mm.view.x2c.X2CTextView", new c0("com.tencent.mm.view.x2c.X2CTextView", null, 80, null, 10, null)), new oh5.l("com.tencent.mm.view.x2c.X2CImageView", new c0("com.tencent.mm.view.x2c.X2CImageView", null, 40, null, 10, null)), new oh5.l("com.tencent.mm.view.x2c.X2CButton", new c0("com.tencent.mm.view.x2c.X2CButton", null, 0, null, 14, null)), new oh5.l("com.tencent.mm.view.x2c.X2CImageButton", new c0("com.tencent.mm.view.x2c.X2CImageButton", null, 0, null, 14, null)), new oh5.l("com.tencent.mm.view.x2c.X2CLinearLayout", new c0("com.tencent.mm.view.x2c.X2CLinearLayout", null, 0, null, 14, null)), new oh5.l("com.tencent.mm.view.x2c.X2CRelativeLayout", new c0("com.tencent.mm.view.x2c.X2CRelativeLayout", null, 0, null, 14, null)), new oh5.l("com.tencent.mm.view.x2c.X2CFrameLayout", new c0("com.tencent.mm.view.x2c.X2CFrameLayout", null, 0, null, 14, null)), new oh5.l("com.tencent.mm.view.x2c.X2CCheckBox", new c0("com.tencent.mm.view.x2c.X2CCheckBox", null, 0, null, 14, null)), new oh5.l("com.tencent.mm.view.x2c.X2CListView", new c0("com.tencent.mm.view.x2c.X2CListView", null, 5, null, 10, null)), new oh5.l("com.tencent.mm.ui.widget.imageview.WeImageButton", new c0("com.tencent.mm.ui.widget.imageview.WeImageButton", null, 0, null, 14, null)), new oh5.l("com.tencent.mm.ui.widget.imageview.WeImageView", new c0("com.tencent.mm.ui.widget.imageview.WeImageView", null, 0, null, 14, null)), new oh5.l("com.tencent.mm.ui.base.NoMeasuredTextView", new c0("com.tencent.mm.ui.base.NoMeasuredTextView", null, 0, null, 14, null)), new oh5.l("com.tencent.mm.ui.conversation.ConversationFolderItemView", new c0("com.tencent.mm.ui.conversation.ConversationFolderItemView", null, 0, null, 14, null)), new oh5.l("com.tencent.mm.plugin.fts.ui.widget.FTSVoiceInputLayoutImpl", new c0("com.tencent.mm.plugin.fts.ui.widget.FTSVoiceInputLayoutImpl", null, 10, null, 10, null)), new oh5.l("com.tencent.mm.kiss.widget.textview.PLSysTextView", new c0("com.tencent.mm.kiss.widget.textview.PLSysTextView", null, 0, null, 14, null)), new oh5.l("com.tencent.mm.plugin.sns.ui.SnsTranslateResultView", new c0("com.tencent.mm.plugin.sns.ui.SnsTranslateResultView", null, 5, null, 10, null)), new oh5.l("com.tencent.mm.plugin.sns.ui.AsyncTextView", new c0("com.tencent.mm.plugin.sns.ui.AsyncTextView", null, 5, null, 10, null)));

    /* renamed from: c, reason: collision with root package name */
    public static Field f343076c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile boolean f343077d;

    public static final void a(q1 q1Var, c0 c0Var) {
        q1Var.getClass();
        int size = c0Var.f343016b.size();
        int i16 = c0Var.f343017c;
        if (size < i16) {
            int i17 = i16 - size;
            for (int i18 = 0; i18 < i17; i18++) {
                try {
                    View view = (View) c0Var.f343018d.invoke(c0Var);
                    if (view != null) {
                        List list = c0Var.f343016b;
                        view.setTag(R.id.psb, 1);
                        list.add(view);
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.X2C.X2CViewCreator", e16, "fillingCacheView: " + c0Var.f343015a, new Object[0]);
                    return;
                }
            }
        }
    }

    public final void b() {
        if (f343077d) {
            return;
        }
        f343077d = true;
        ah0.v.M("X2C_VIEW_THREAD", false, l1.f343054d);
    }

    public View c(Context context, String name) throws IllegalAccessException, IllegalArgumentException {
        Field field;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(name, "name");
        c0 c0Var = (c0) ((LinkedHashMap) f343075b).get(name);
        View view = null;
        if (c0Var != null && (field = f343076c) != null) {
            List list = c0Var.f343016b;
            boolean z16 = !list.isEmpty();
            q1 q1Var = f343074a;
            if (z16) {
                view = (View) eo.l.a(list);
                field.set(view, context);
                if (list.size() < c0Var.f343017c / 2) {
                    q1Var.b();
                }
            } else {
                q1Var.b();
            }
        }
        return view;
    }
}
