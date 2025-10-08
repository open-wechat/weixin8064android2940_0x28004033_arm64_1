package y62;

import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.live.plugin.view.gift.FinderLiveCustomGiftTagView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class tg extends ClickableSpan {

    /* renamed from: d */
    public final WeakReference f431788d;

    /* renamed from: e */
    public final String f431789e;

    public tg(WeakReference rController, String str) {
        kotlin.jvm.internal.o.g(rController, "rController");
        this.f431788d = rController;
        this.f431789e = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$CustomTextClickSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        th thVar = (th) this.f431788d.get();
        if (thVar != null) {
            List list = thVar.K;
            String str = this.f431789e;
            if (list != null) {
                Iterator it = list.iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    } else if (kotlin.jvm.internal.o.b(((z52.d) it.next()).a(), str)) {
                        break;
                    } else {
                        i16++;
                    }
                }
                FinderLiveCustomGiftTagView finderLiveCustomGiftTagView = thVar.f431802x;
                if (finderLiveCustomGiftTagView != null) {
                    finderLiveCustomGiftTagView.b(i16);
                }
                ViewPager viewPager = thVar.f431803y;
                if (viewPager != null) {
                    viewPager.setCurrentItem(i16, false);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e(thVar.f431791m, "selectComponent " + str + " but index is null!", null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$CustomTextClickSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(Color.parseColor("#7D90A9"));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}
