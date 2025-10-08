package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import java.util.Map;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class x extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final String f99207e;

    /* renamed from: f, reason: collision with root package name */
    public final int f99208f;

    public x(String finderUsername, int i16) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        this.f99207e = finderUsername;
        this.f99208f = i16;
    }

    public static final void n(x xVar, c75.s0 s0Var, boolean z16, long j16) {
        xVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCollectionFilterConvert", "isNext: " + z16 + ", feedId:" + j16, null);
        sf2.d0 d0Var = (sf2.d0) s0Var.f20435i;
        Intent intent = new Intent();
        intent.putExtra("key_topic_type", d0Var.f355304d.getInteger(21));
        ss0 ss0Var = d0Var.f355304d;
        String string = ss0Var.getString(1);
        if (string == null) {
            string = "";
        }
        long j17 = ss0Var.getLong(0);
        long j18 = ss0Var.getLong(8);
        intent.putExtra("key_topic_title", string);
        intent.putExtra("KEY_TOPIC_ID", j17);
        if (z16) {
            intent.putExtra("KEY_OPEN_PLAYLIST_DRAWER", false);
            intent.putExtra("key_ref_object_id", j18);
        } else {
            intent.putExtra("KEY_OPEN_PLAYLIST_DRAWER", true);
            intent.putExtra("key_ref_object_id", j16);
        }
        fz fzVar = jz.f126821y1;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).kh(context, intent);
    }

    @Override // c75.r
    public int e() {
        return R.layout.b6g;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        int i18;
        long j16;
        int i19;
        ss0 ss0Var;
        Object[] objArr;
        Intent intent;
        Intent intent2;
        sf2.d0 item = (sf2.d0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.eaj);
        TextView textView2 = (TextView) holder.n(R.id.eag);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        ss0 ss0Var2 = item.f355304d;
        String string = ss0Var2.getString(1);
        if (string == null) {
            string = "";
        }
        ((w90.e) xVar).getClass();
        Context context = holder.f20431e;
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
        boolean z17 = context instanceof MMActivity;
        MMActivity mMActivity = z17 ? (MMActivity) context : null;
        long longExtra = (mMActivity == null || (intent2 = mMActivity.getIntent()) == null) ? 0L : intent2.getLongExtra("finder_read_feed_id", -1L);
        boolean zB = j45.t.b(z17 ? (MMActivity) context : null);
        MMActivity mMActivity2 = z17 ? (MMActivity) context : null;
        long longExtra2 = (mMActivity2 == null || (intent = mMActivity2.getIntent()) == null) ? 0L : intent.getLongExtra("key_finder_collection_id", 0L);
        fk2.x1 x1Var = fk2.x1.f230685a;
        if (i16 == 0 && zB && longExtra2 != 0) {
            Boolean bool = (Boolean) dl2.t.f214869b.get(Long.valueOf(longExtra));
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            boolean zBooleanValue = bool.booleanValue();
            if (ss0Var2.getLong(8) != 0 && zBooleanValue) {
                textView2.setText(context.getString(R.string.etj));
                if (item.f355305e) {
                    textView2.setVisibility(0);
                } else {
                    item.f355305e = true;
                    textView2.postDelayed(new w(textView2), 500L);
                }
                textView2.setOnClickListener(new r(this, holder, longExtra));
                holder.itemView.setOnClickListener(new t(this, holder, textView, textView2));
            } else if (ss0Var2.getLong(8) == 0 || !zBooleanValue) {
                textView2.setText(context.getString(R.string.eti));
                if (item.f355305e) {
                    textView2.setVisibility(0);
                } else {
                    item.f355305e = true;
                    textView2.postDelayed(new w(textView2), 500L);
                }
                holder.itemView.setOnClickListener(new u(this, holder, longExtra, textView2));
            } else {
                textView2.setVisibility(8);
            }
            kotlin.jvm.internal.o.d(textView2);
            i18 = 0;
            j16 = longExtra;
            objArr = null;
            i19 = 1;
            ss0Var = ss0Var2;
            fk2.x1.l(x1Var, textView2, "watch_next_episode", 0, 0, o(ss0Var2, longExtra), null, 44, null);
        } else {
            i18 = 0;
            j16 = longExtra;
            i19 = 1;
            ss0Var = ss0Var2;
            objArr = null;
            textView2.setVisibility(8);
        }
        if (this.f99208f == i19) {
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            fk2.x1.l(x1Var, itemView, "member_zone_collection", 8, 0, ph5.c1.j(new oh5.l("author_finder_username", this.f99207e), new oh5.l("collection_id", ah0.v.t(ss0Var.getLong(i18))), new oh5.l("collection_location_id", Integer.valueOf(i16))), null, 40, null);
        } else {
            View itemView2 = holder.itemView;
            kotlin.jvm.internal.o.f(itemView2, "itemView");
            fk2.x1.l(x1Var, itemView2, "collection_tag", 0, 0, o(ss0Var, j16), null, 44, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCollectionFilterConvert", "item hash:" + item.hashCode() + ", topic:" + ss0Var.getString(i19), objArr);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final Map o(ss0 ss0Var, long j16) {
        return ph5.c1.j(new oh5.l("collection_id", ah0.v.t(ss0Var.getLong(0))), new oh5.l("feed_id", ah0.v.t(j16)));
    }
}
