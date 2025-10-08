package ia4;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.transvoice.ui.LanguageChoiceLayout;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.chat.j2;
import com.tencent.mm.sdk.platformtools.x8;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LanguageChoiceLayout f268955d;

    public h(LanguageChoiceLayout languageChoiceLayout) {
        this.f268955d = languageChoiceLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/transvoice/ui/LanguageChoiceLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LanguageChoiceLayout languageChoiceLayout = this.f268955d;
        l lVar = languageChoiceLayout.f165435m;
        if (lVar != null) {
            int i16 = languageChoiceLayout.f165434i.f279005e;
            ChatFooter chatFooter = ((j2) lVar).f180063a;
            chatFooter.f179782w5 = i16;
            if (x8.K0((String) ((HashMap) chatFooter.f179713k5).get(Integer.valueOf(i16)))) {
                long jNanoTime = System.nanoTime() | KeyboardMap.kValueMask;
                if (jNanoTime < 0) {
                    jNanoTime = Math.abs(jNanoTime);
                }
                gw0.z zVar = new gw0.z(String.valueOf(jNanoTime));
                chatFooter.f179731o3.a(zVar);
                chatFooter.a1(chatFooter.f179782w5, false, zVar, true);
            } else {
                ChatFooter.d(chatFooter);
                ChatFooter.e(chatFooter);
            }
            chatFooter.getContext().getSharedPreferences("voice2txt_sp", 0).edit().putInt(chatFooter.f179676d, chatFooter.f179782w5).apply();
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.transvoice.model.g gVar = chatFooter.f179744q3;
            gVar.f165413k = jCurrentTimeMillis;
            gVar.f165416n = 0;
            gVar.f165417o = 0L;
            gVar.f165418p = 0;
            gVar.f165421s = 0;
            gVar.f165422t = 0;
            gVar.f165423u = 0;
        }
        languageChoiceLayout.a();
        ie0.a.h(this, "com/tencent/mm/plugin/transvoice/ui/LanguageChoiceLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
