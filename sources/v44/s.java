package v44;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import b54.x;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import ht4.u0;
import ia0.f1;
import ja0.k0;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class s extends wm.a {

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f378330e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public di5.q f378331f;

    /* renamed from: g, reason: collision with root package name */
    public di5.q f378332g;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f378330e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        wm.j holder = (wm.j) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        q5.a aVar = holder.f20433g;
        kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.databinding.TextStatusGreetingItemBinding");
        l54.d dVar = (l54.d) aVar;
        Object obj = this.f378330e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        y44.e eVar = (y44.e) obj;
        holder.f20435i = eVar;
        x05.a.a(dVar.f296057b, eVar.field_session_id);
        int i17 = eVar.M;
        boolean z16 = false;
        TextView textView = dVar.f296061f;
        if (i17 == 0) {
            textView.setVisibility(8);
        } else if (i17 == 1) {
            textView.setVisibility(0);
            textView.setText(R.string.f49117jw4);
        } else if (i17 == 2) {
            textView.setVisibility(0);
            textView.setText(R.string.jwm);
        }
        b64.r rVarDa = ((x) n0.c(x.class)).da(eVar.field_session_id);
        k0 k0Var = (k0) n0.c(k0.class);
        String str = eVar.field_session_id;
        String str2 = rVarDa != null ? rVarDa.field_nickname : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        s44.c cVar = s44.c.PRIVATE_CONVERSATION_LIST;
        TextView textView2 = dVar.f296059d;
        textView2.setText(((f1) k0Var).da(textView2, str, str3, cVar, textView2.getTextSize()));
        dVar.f296060e.setText(eVar.field_plain);
        b64.r rVarDa2 = ((x) n0.c(x.class)).da(eVar.field_session_id);
        if (rVarDa2 != null && rVarDa2.field_canTalk == 1) {
            z16 = true;
        }
        dVar.f296058c.setText(holder.f20431e.getResources().getString(z16 ? R.string.jvw : R.string.jvx));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.czg, parent, false);
        int i17 = R.id.a9o;
        ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.a9o);
        if (imageView != null) {
            i17 = R.id.azj;
            Button button = (Button) q5.b.a(viewInflate, R.id.azj);
            if (button != null) {
                i17 = R.id.civ;
                TextView textView = (TextView) q5.b.a(viewInflate, R.id.civ);
                if (textView != null) {
                    i17 = R.id.cua;
                    TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.cua);
                    if (textView2 != null) {
                        i17 = R.id.o7j;
                        TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.o7j);
                        if (textView3 != null) {
                            i17 = R.id.o_5;
                            TextView textView4 = (TextView) q5.b.a(viewInflate, R.id.o_5);
                            if (textView4 != null) {
                                LinearLayout linearLayout = (LinearLayout) viewInflate;
                                l54.d dVar = new l54.d(linearLayout, imageView, button, textView, textView2, textView3, textView4);
                                kotlin.jvm.internal.o.f(linearLayout, "getRoot(...)");
                                wm.j jVar = new wm.j(linearLayout, dVar);
                                View itemView = jVar.itemView;
                                kotlin.jvm.internal.o.f(itemView, "itemView");
                                itemView.setOnClickListener(new p(jVar, this));
                                itemView.setOnLongClickListener(new q(jVar, this));
                                button.setOnClickListener(new r(itemView));
                                return jVar;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i17)));
    }

    @Override // wm.a
    public List v() {
        return this.f378330e;
    }

    @Override // wm.a
    public void w(boolean z16, List convs) {
        kotlin.jvm.internal.o.g(convs, "convs");
        int itemCount = getItemCount();
        this.f378330e.addAll(convs);
        notifyItemRangeInserted(itemCount, convs.size());
    }

    @Override // wm.a
    public boolean x(String str, u0 u0Var) {
        if (str == null || u0Var == null) {
            return false;
        }
        m2.j("MicroMsg.TextStatus.TextStatusGreetingAdapter", "[onConversationStorageChange] eventData.eventId = " + u0Var.f264843b + ",obj=" + u0Var.f264845d, null);
        Object obj = u0Var.f264845d;
        if (obj instanceof y44.e) {
            ah0.v.V(new m(u0Var, this));
        } else if (obj instanceof b64.r) {
            ah0.v.V(new n(u0Var, this));
        } else {
            if (!(obj instanceof y44.a)) {
                return false;
            }
            ah0.v.V(new o(u0Var, this));
        }
        return true;
    }
}
