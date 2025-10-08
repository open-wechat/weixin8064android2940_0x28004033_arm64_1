package t32;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a30;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class i0 extends b0 {

    /* renamed from: t */
    public final ArrayList f360444t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f360444t = new ArrayList();
    }

    @Override // t32.b0
    public t A(int i16) {
        return (i16 < 0 || i16 >= G()) ? super.A(i16 - G()) : H(i16);
    }

    @Override // t32.b0, androidx.recyclerview.widget.c2
    /* renamed from: C */
    public wm.j onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 != 10000) {
            return super.onCreateViewHolder(parent, i16);
        }
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.afs, parent, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        TextView textView = (TextView) q5.b.a(viewInflate, R.id.o_z);
        if (textView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.o_z)));
        }
        y32.g gVar = new y32.g(frameLayout, frameLayout, textView);
        kotlin.jvm.internal.o.f(frameLayout, "getRoot(...)");
        return new wm.j(frameLayout, gVar);
    }

    public final int G() {
        return this.f360444t.size();
    }

    public final t H(int i16) {
        ArrayList arrayList = this.f360444t;
        if (!(i16 >= 0 && i16 < arrayList.size())) {
            arrayList = null;
        }
        t tVar = arrayList != null ? (t) arrayList.get(i16) : null;
        return tVar == null ? a30.f119328e.a() : tVar;
    }

    @Override // t32.b0, androidx.recyclerview.widget.c2
    public int getItemCount() {
        return super.getItemCount() + G();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return A(i16).field_type;
    }

    @Override // androidx.recyclerview.widget.c2
    public void o(int i16) {
        notifyItemChanged(i16 + G());
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List payloads) {
        wm.j holder = (wm.j) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        t tVarA = A(i16);
        int iG = G();
        q5.a aVar = holder.f20433g;
        if (i16 >= iG) {
            super.onBindViewHolder(holder, i16, payloads);
            kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.databinding.FinderConversationItemBinding");
            y32.f fVar = (y32.f) aVar;
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
            int integer = bVarT != null ? bVarT.D0().getInteger(49) : 0;
            if ((integer == 2 || integer == 3) || !kotlin.jvm.internal.o.b(tVarA.field_sessionId, "findersayhisessionholder")) {
                return;
            }
            fVar.f429141g.setVisibility(8);
            fVar.f429140f.setVisibility(8);
            fVar.f429139e.setVisibility(8);
            TextView textView = fVar.f429138d;
            textView.setVisibility(0);
            textView.setText(context.getResources().getString(R.string.cqg));
            return;
        }
        if (kotlin.jvm.internal.o.b("finder_system_message", tVarA.field_sessionId)) {
            super.onBindViewHolder(holder, i16, payloads);
            kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.databinding.FinderConversationItemBinding");
            ((y32.f) aVar).f429136b.setImageResource(R.drawable.aa4);
            return;
        }
        if (kotlin.jvm.internal.o.b("finder_wx_system_message", tVarA.field_sessionId)) {
            super.onBindViewHolder(holder, i16, payloads);
            kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.databinding.FinderConversationItemBinding");
            y32.f fVar2 = (y32.f) aVar;
            fVar2.f429136b.setImageResource(R.drawable.aa4);
            String str = tVarA.field_digest;
            fVar2.f429138d.setText(str != null ? str : "");
            return;
        }
        if (tVarA.field_type == 10000) {
            kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.databinding.FinderConversationSysTipsItemBinding");
            y32.g gVar = (y32.g) aVar;
            String str2 = tVarA.f360519z1;
            gVar.f429148b.setText(str2 != null ? str2 : "");
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void p(int i16) {
        if (i16 >= 0) {
            notifyItemInserted(i16 + G());
        } else {
            notifyItemInserted(1);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void q(int i16, int i17) {
        notifyItemRangeInserted(i16 + G(), i17);
    }

    @Override // androidx.recyclerview.widget.c2
    public void r(int i16) {
        notifyItemRemoved(i16 + G());
    }
}
