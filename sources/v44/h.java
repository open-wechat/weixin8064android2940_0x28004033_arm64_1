package v44;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.tools.tb;
import e54.x;
import ht4.u0;
import ia0.f1;
import ja0.k0;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.h0;
import ph5.n0;
import qp4.m1;

/* loaded from: classes9.dex */
public final class h extends wm.a {

    /* renamed from: e */
    public final LinkedList f378306e = new LinkedList();

    /* renamed from: f */
    public final HashMap f378307f = new HashMap();

    /* renamed from: g */
    public di5.q f378308g;

    /* renamed from: h */
    public di5.q f378309h;

    public static final void A(h hVar) {
        hVar.getClass();
        x.f218689d.p().getClass();
        LinkedList linkedList = hVar.f378306e;
        if (linkedList.size() > 0) {
            Object obj = linkedList.get(0);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            if (z44.b.a((y44.a) obj)) {
                linkedList.remove(0);
                hVar.notifyItemRemoved(0);
            }
        }
    }

    public static final void y(h hVar, y44.a aVar) {
        int iNextIndex;
        HashMap map = hVar.f378307f;
        y44.a aVar2 = (y44.a) map.get(aVar.field_sessionId);
        LinkedList linkedList = hVar.f378306e;
        int iA0 = n0.a0(linkedList, aVar2);
        if (iA0 >= 0) {
            linkedList.remove(iA0);
            hVar.notifyItemRemoved(iA0);
        }
        aVar.y0();
        ListIterator listIterator = linkedList.listIterator(linkedList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            y44.a aVar3 = (y44.a) listIterator.previous();
            if (aVar3.field_placedFlag > 0 || kotlin.jvm.internal.o.b(aVar3.field_sessionId, "textstatussayhisessionholder")) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        int i16 = iNextIndex >= 0 ? iNextIndex + 1 : 0;
        linkedList.add(i16, aVar);
        hVar.notifyItemInserted(i16);
        map.remove(aVar.field_sessionId);
        String field_sessionId = aVar.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        map.put(field_sessionId, aVar);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f378306e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        CharSequence charSequenceI;
        String str;
        wm.j holder = (wm.j) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        q5.a aVar = holder.f20433g;
        kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.databinding.TextStatusConversationItemBinding");
        l54.b bVar = (l54.b) aVar;
        Object obj = this.f378306e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        y44.a aVar2 = (y44.a) obj;
        holder.f20435i = aVar2;
        if (z44.b.a(aVar2)) {
            bVar.f296046c.setText(aVar2.f429746l1);
            x xVar = x.f218689d;
            y44.e eVarG0 = xVar.p().G0();
            str = "";
            if (eVarG0 != null) {
                b64.r rVarDa = ((b54.x) bv4.n0.c(b54.x.class)).da(eVarG0.field_session_id);
                String str2 = rVarDa != null ? rVarDa.field_nickname : null;
                str = (str2 != null ? str2 : "") + '\uff1a' + eVarG0.field_plain;
            }
            bVar.f296047d.setText(str);
            bVar.f296050g.setVisibility(c54.b.x0(xVar.p(), 0, 1, null) <= 0 ? 8 : 0);
            bVar.f296049f.setVisibility(8);
            x05.a.a(bVar.f296045b, aVar2.field_sessionId);
            return;
        }
        x05.a.a(bVar.f296045b, aVar2.field_sessionId);
        k0 k0Var = (k0) bv4.n0.c(k0.class);
        String str3 = aVar2.field_sessionId;
        CharSequence charSequence = aVar2.f429748y0;
        s44.c cVar = s44.c.PRIVATE_CONVERSATION_LIST;
        TextView textView = bVar.f296046c;
        textView.setText(((f1) k0Var).da(textView, str3, charSequence, cVar, textView.getTextSize()));
        Context context = a3.f181960a;
        String str4 = aVar2.field_editingMsg;
        if (str4 == null || wk5.n0.K(str4)) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str5 = aVar2.field_digest;
            ((w90.e) xVar2).getClass();
            charSequenceI = a0.i(context, str5);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(context.getString(R.string.jw8));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.a31)), 0, spannableStringBuilder.length(), 33);
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) " ");
            x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
            String str6 = aVar2.field_editingMsg;
            ((w90.e) xVar3).getClass();
            spannableStringBuilderAppend.append((CharSequence) a0.i(context, str6));
            charSequenceI = spannableStringBuilder;
        }
        bVar.f296047d.setText(charSequenceI);
        Context context2 = itemView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        bVar.f296048e.setText(String.valueOf(aVar2.field_status == 1 ? context2.getString(R.string.juv) : m1.f(context2, aVar2.field_updateTime, true)));
        int i17 = (aVar2.field_unReadCount <= 0 || aVar2.field_readStatus != 0) ? 8 : 0;
        TextView textView2 = bVar.f296049f;
        textView2.setVisibility(i17);
        textView2.setText(String.valueOf(aVar2.field_unReadCount));
        textView2.setBackgroundResource(tb.b(itemView.getContext(), aVar2.field_unReadCount));
        textView2.setTextSize(0, is4.a.f(itemView.getContext(), R.dimen.ad3) * is4.a.m(itemView.getContext()));
        int visibility = textView2.getVisibility();
        TextView textView3 = bVar.f296050g;
        if (visibility != 0 && aVar2.field_readStatus == 0 && aVar2.field_isRedDot == 1) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.cz0, parent, false);
        int i17 = R.id.a9o;
        ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.a9o);
        if (imageView != null) {
            i17 = R.id.civ;
            TextView textView = (TextView) q5.b.a(viewInflate, R.id.civ);
            if (textView != null) {
                i17 = R.id.cua;
                TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.cua);
                if (textView2 != null) {
                    i17 = R.id.o7m;
                    TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.o7m);
                    if (textView3 != null) {
                        i17 = R.id.o_4;
                        TextView textView4 = (TextView) q5.b.a(viewInflate, R.id.o_4);
                        if (textView4 != null) {
                            i17 = R.id.o_5;
                            TextView textView5 = (TextView) q5.b.a(viewInflate, R.id.o_5);
                            if (textView5 != null) {
                                RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                                l54.b bVar = new l54.b(relativeLayout, imageView, textView, textView2, textView3, textView4, textView5);
                                kotlin.jvm.internal.o.f(relativeLayout, "getRoot(...)");
                                wm.j jVar = new wm.j(relativeLayout, bVar);
                                View itemView = jVar.itemView;
                                kotlin.jvm.internal.o.f(itemView, "itemView");
                                itemView.setOnClickListener(new e(jVar, this));
                                itemView.setOnLongClickListener(new f(jVar, this));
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
        return this.f378306e;
    }

    @Override // wm.a
    public void w(boolean z16, List convs) {
        kotlin.jvm.internal.o.g(convs, "convs");
        ah0.v.V(new g(this, convs));
    }

    @Override // wm.a
    public boolean x(String str, u0 u0Var) {
        if (str == null || u0Var == null) {
            return false;
        }
        Object obj = u0Var.f264845d;
        if (obj instanceof y44.a) {
            h0 h0Var = new h0();
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.conversation.data.TextStatusConversation");
            h0Var.f292782d = (y44.a) obj;
            ah0.v.V(new a(u0Var, this, h0Var));
        } else {
            String str2 = u0Var.f264842a;
            String[] strArr = c54.b.f19698e;
            if (kotlin.jvm.internal.o.b(str2, c54.b.f19699f)) {
                ah0.v.V(new b(this));
            } else {
                Object obj2 = u0Var.f264845d;
                if (obj2 instanceof y44.e) {
                    ah0.v.V(new c(u0Var, this));
                } else {
                    if (!(obj2 instanceof b64.r)) {
                        return false;
                    }
                    ah0.v.V(new d(this, u0Var));
                }
            }
        }
        return true;
    }
}
