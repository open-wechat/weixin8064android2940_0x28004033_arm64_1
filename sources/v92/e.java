package v92;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import ph5.c0;

/* loaded from: classes14.dex */
public final class e extends r92.c {

    /* renamed from: b, reason: collision with root package name */
    public static final g f380348b;

    static {
        new b(null);
        f380348b = h.a(a.f380343d);
    }

    @Override // r92.c
    public String d() {
        return "KTVRoomLayout";
    }

    @Override // r92.c
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(ArrayList viewList, r92.d adapter, LiveVoiceRoomLayoutView parent) {
        o.g(viewList, "viewList");
        o.g(adapter, "adapter");
        o.g(parent, "parent");
        int i16 = 0;
        for (Object obj : viewList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            View view = (View) obj;
            f(view, adapter, i16);
            parent.getContentLayout().addView(view);
            if (i16 == 0) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = is4.a.b(parent.getContext(), 6);
                }
            }
            i16 = i17;
        }
    }

    @Override // r92.c
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void a(LiveVoiceRoomLayoutView parent) {
        o.g(parent, "parent");
        d dVar = new d(parent, this);
        if (parent.getWidth() == 0 || parent.getHeight() == 0) {
            parent.getViewTreeObserver().addOnPreDrawListener(new c(parent, dVar));
        } else {
            dVar.invoke();
        }
    }
}
