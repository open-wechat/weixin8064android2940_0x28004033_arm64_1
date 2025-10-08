package ta2;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import di5.p;
import fj0.d;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import md2.k4;
import oe2.o1;
import oe2.p1;
import oe2.w;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final View f362838a;

    /* renamed from: b, reason: collision with root package name */
    public final p f362839b;

    /* renamed from: c, reason: collision with root package name */
    public b f362840c;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f362841d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f362842e;

    /* renamed from: f, reason: collision with root package name */
    public l92.a f362843f;

    /* renamed from: g, reason: collision with root package name */
    public final View f362844g;

    public c(View root, p onClickInvoke) throws Resources.NotFoundException {
        o.g(root, "root");
        o.g(onClickInvoke, "onClickInvoke");
        this.f362838a = root;
        this.f362839b = onClickInvoke;
        this.f362840c = b.f362835d;
        this.f362841d = (ImageView) root.findViewById(R.id.a_1);
        this.f362842e = (TextView) root.findViewById(R.id.kb_);
        this.f362844g = root.findViewById(R.id.dfl);
        c();
        root.setOnClickListener(new a(this));
    }

    public final void a(l92.a aVar) throws Resources.NotFoundException {
        xd2.p pVar;
        this.f362843f = aVar;
        f0 f0Var = null;
        if (aVar != null && (pVar = aVar.f296806a) != null) {
            View view = this.f362844g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/voiceroom/view/FinderLiveVoiceRoomEditItem", "bindMicUserData", "(Lcom/tencent/mm/plugin/finder/live/mic/FinderLiveMicCoverData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/voiceroom/view/FinderLiveVoiceRoomEditItem", "bindMicUserData", "(Lcom/tencent/mm/plugin/finder/live/mic/FinderLiveMicCoverData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ImageView avatarIconView = this.f362841d;
            avatarIconView.setVisibility(0);
            boolean zL3 = d3.L3(pVar.f422721c);
            p1 p1Var = p1.f319052a;
            if (zL3) {
                d dVarA = p1Var.a();
                w wVar = new w(pVar.f422720b, null, 2, null);
                o.f(avatarIconView, "avatarIconView");
                dVarA.c(wVar, avatarIconView, p1Var.h(o1.f319029h));
            } else {
                d dVarL = p1Var.l();
                w wVar2 = new w(pVar.f422720b, null, 2, null);
                o.f(avatarIconView, "avatarIconView");
                dVarL.c(wVar2, avatarIconView, p1Var.h(o1.f319033o));
            }
            String strG0 = k4.G0(k4.f304092a, pVar.f422721c, pVar.f422722d, false, 4, null);
            TextView textView = this.f362842e;
            textView.setText(strG0);
            textView.setTextColor(this.f362838a.getContext().getResources().getColor(R.color.FG_0));
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            c();
        }
    }

    public final void b(boolean z16) {
        View view = this.f362838a;
        if (z16) {
            l92.a aVar = this.f362843f;
            if ((aVar != null ? aVar.f296806a : null) != null) {
                this.f362840c = b.f362836e;
                view.setSelected(true);
                return;
            }
        }
        this.f362840c = b.f362835d;
        view.setSelected(false);
    }

    public final void c() throws Resources.NotFoundException {
        View view = this.f362844g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/voiceroom/view/FinderLiveVoiceRoomEditItem", "showEmptyItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/voiceroom/view/FinderLiveVoiceRoomEditItem", "showEmptyItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f362841d.setVisibility(8);
        View view2 = this.f362838a;
        String string = view2.getContext().getResources().getString(R.string.m0t);
        TextView textView = this.f362842e;
        textView.setText(string);
        textView.setTextColor(view2.getContext().getResources().getColor(R.color.FG_2));
    }
}
