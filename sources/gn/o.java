package gn;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class o extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ WeakReference f254644e;

    /* renamed from: f */
    public final /* synthetic */ String f254645f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(WeakReference weakReference, String str) {
        super(1, null);
        this.f254644e = weakReference;
        this.f254645f = str;
    }

    @Override // p53.a
    public void a(View widget) {
        kotlin.jvm.internal.o.g(widget, "widget");
        Context context = (Context) this.f254644e.get();
        if (context != null) {
            Intent intent = new Intent();
            intent.putExtra("highlight_auto_translation", true);
            intent.putExtra("from_talker", this.f254645f);
            intent.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageIntroduceUI");
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/chatting/translation/HandleAutoTranslationTipClickListener$handleTemplate$1", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/chatting/translation/HandleAutoTranslationTipClickListener$handleTemplate$1", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
