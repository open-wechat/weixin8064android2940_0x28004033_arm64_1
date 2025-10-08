package com.tencent.mm.plugin.topstory.ui.uic;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.HomePageSearchResultChangedEvent;
import com.tencent.mm.autogen.events.UpdateSearchIconVisibilityEvent;
import com.tencent.mm.plugin.topstory.ui.home.j;
import com.tencent.mm.repairer.config.longvideo.RepairerConfigLongVideoSearch;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.jvm.internal.o;
import o94.y;
import ob3.a;
import oh5.g;
import oh5.h;
import oh5.n;
import qy1.d;
import w94.i;

/* loaded from: classes9.dex */
public final class TopStorySearchUIC extends a {

    /* renamed from: d */
    public final g f165141d;

    /* renamed from: e */
    public final TopStorySearchUIC$searchIconVisibilityListener$1 f165142e;

    /* renamed from: f */
    public final TopStorySearchUIC$homePageSearchResultChangedListener$1 f165143f;

    /* renamed from: g */
    public boolean f165144g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.topstory.ui.uic.TopStorySearchUIC$searchIconVisibilityListener$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tencent.mm.plugin.topstory.ui.uic.TopStorySearchUIC$homePageSearchResultChangedListener$1] */
    public TopStorySearchUIC(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f165141d = h.a(new i(activity));
        final b0 b0Var = b0.f50648d;
        this.f165142e = new IListener<UpdateSearchIconVisibilityEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.topstory.ui.uic.TopStorySearchUIC$searchIconVisibilityListener$1
            {
                this.__eventId = -855851730;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                UpdateSearchIconVisibilityEvent event = (UpdateSearchIconVisibilityEvent) iEvent;
                o.g(event, "event");
                event.f52263g.getClass();
                throw null;
            }
        };
        this.f165143f = new IListener<HomePageSearchResultChangedEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.topstory.ui.uic.TopStorySearchUIC$homePageSearchResultChangedListener$1
            {
                this.__eventId = -1200661207;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HomePageSearchResultChangedEvent event = (HomePageSearchResultChangedEvent) iEvent;
                o.g(event, "event");
                event.f51784g.getClass();
                throw null;
            }
        };
    }

    public final void I3(boolean z16) {
        y yVarH = ((j) ((n) this.f165141d).getValue()).h();
        if (yVarH != null && yVarH.f317461b == 20002) {
            d.g().c(new RepairerConfigLongVideoSearch());
        }
        m2.k();
        if (this.f165144g) {
            this.f165144g = false;
        }
        View viewFindViewById = findViewById(R.id.ogi);
        o.f(viewFindViewById, "findViewById(...)");
        viewFindViewById.setContentDescription(getString(R.string.cvh));
        viewFindViewById.setOnClickListener(new w94.g(this));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/uic/TopStorySearchUIC", "handleSearchButtonVisibility", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/topstory/ui/uic/TopStorySearchUIC", "handleSearchButtonVisibility", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        alive();
        alive();
        F3(new w94.h(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        dead();
        dead();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }
}
