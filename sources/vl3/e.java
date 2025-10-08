package vl3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;
import nt0.x1;
import p53.u0;
import tl3.i0;

/* loaded from: classes9.dex */
public final class e extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public b f384314e;

    @Override // c75.r
    public s0 d(RecyclerView recyclerView, View convertView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(convertView, "convertView");
        return new c(this, convertView);
    }

    @Override // c75.r
    public int e() {
        return R.layout.clc;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        cm3.i iVarD;
        Resources resources;
        Resources resources2;
        a exclusive = (a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(exclusive, "exclusive");
        if (holder instanceof c) {
            if (!(list == null || list.isEmpty())) {
                c cVar2 = (c) holder;
                Object obj = list.get(0);
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                n(cVar2, bool != null ? bool.booleanValue() : false, exclusive);
                return;
            }
            c cVar3 = (c) holder;
            yq4.i iVar = exclusive.f384297d;
            String str = iVar.f438757d;
            if (str != null) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).fa(cVar3.f384306p, str);
                ((o53.a) ((u0) n0.c(u0.class))).getClass();
                cVar3.f384305o.setText(x1.c(str));
                Context context = cVar3.itemView.getContext();
                Context context2 = cVar3.itemView.getContext();
                int color = -16777216;
                Drawable drawableE = gk.e(context, R.raw.icons_filled_more, (context2 == null || (resources2 = context2.getResources()) == null) ? -16777216 : resources2.getColor(R.color.FG_0));
                WeImageView weImageView = cVar3.f384307q;
                weImageView.setImageDrawable(drawableE);
                Context context3 = cVar3.itemView.getContext();
                if (context3 != null && (resources = context3.getResources()) != null) {
                    color = resources.getColor(R.color.FG_0);
                }
                weImageView.setIconColor(color);
                weImageView.setOnClickListener(new d(this, exclusive, cVar3));
            }
            String str2 = iVar.f438757d;
            if (str2 != null && ((iVarD = i0.d(str2)) != null || (iVarD = xl3.b.a(str2.hashCode())) != null)) {
                TextView textView = (TextView) cVar3.itemView.findViewById(R.id.diq);
                ImageView imageView = (ImageView) cVar3.itemView.findViewById(R.id.m4s);
                jm3.u uVar = cVar3.f384304n;
                uVar.getClass();
                uVar.f281350d = iVarD;
                int i18 = iVarD.j() ? R.dimen.f36462bl : R.dimen.f36756jp;
                Context context4 = uVar.f281349c;
                int iH = is4.a.h(context4, i18);
                MMAnimateView mMAnimateView = uVar.f281347a;
                mMAnimateView.setPadding(iH, iH, iH, iH);
                int i19 = iVarD.j() ? R.raw.icons_filled_specialplay : R.raw.icons_filled_ringing;
                uVar.f281348b = i19;
                mMAnimateView.setImageDrawable(gk.e(context4, i19, context4.getResources().getColor(R.color.FG_0)));
                if (iVarD.f25289n) {
                    if (textView != null) {
                        textView.setText(is4.a.r(cVar3.itemView.getContext(), R.string.i3f));
                    }
                    if (textView != null) {
                        textView.setTextColor(is4.a.d(cVar3.itemView.getContext(), R.color.FG_4));
                    }
                    if (imageView != null) {
                        Context context5 = cVar3.itemView.getContext();
                        kotlin.jvm.internal.o.f(context5, "getContext(...)");
                        int iD = is4.a.d(context5, R.color.a38);
                        Drawable drawableMutate = is4.a.i(context5, R.raw.icons_filled_error).mutate();
                        kotlin.jvm.internal.o.f(drawableMutate, "mutate(...)");
                        drawableMutate.setColorFilter(new PorterDuffColorFilter(Color.argb(Color.alpha(iD), Color.red(iD), Color.green(iD), Color.blue(iD)), PorterDuff.Mode.SRC_ATOP));
                        drawableMutate.setAlpha(Color.alpha(iD));
                        imageView.setImageDrawable(drawableMutate);
                    }
                    uVar.a(false);
                } else {
                    if (iVarD.j()) {
                        if (textView != null) {
                            textView.setText(iVarD.f25283h);
                        }
                    } else if (textView != null) {
                        StringBuilder sb6 = new StringBuilder();
                        String str3 = iVarD.f25283h;
                        if (str3 == null) {
                            str3 = "";
                        }
                        sb6.append(str3);
                        sb6.append(" - ");
                        String str4 = iVarD.f25285j;
                        sb6.append(str4 != null ? str4 : "");
                        textView.setText(sb6.toString());
                    }
                    if (textView != null) {
                        textView.setTextColor(is4.a.d(cVar3.itemView.getContext(), R.color.FG_0));
                    }
                    if (imageView != null) {
                        Context context6 = cVar3.itemView.getContext();
                        kotlin.jvm.internal.o.f(context6, "getContext(...)");
                        int iD2 = is4.a.d(context6, R.color.FG_0);
                        Drawable drawableMutate2 = is4.a.i(context6, R.raw.icons_filled_ringing).mutate();
                        kotlin.jvm.internal.o.f(drawableMutate2, "mutate(...)");
                        drawableMutate2.setColorFilter(new PorterDuffColorFilter(Color.argb(Color.alpha(iD2), Color.red(iD2), Color.green(iD2), Color.blue(iD2)), PorterDuff.Mode.SRC_ATOP));
                        drawableMutate2.setAlpha(Color.alpha(iD2));
                        imageView.setImageDrawable(drawableMutate2);
                    }
                    uVar.a(true);
                }
            }
            n(cVar3, exclusive.f384298e, exclusive);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void n(c cVar, boolean z16, a aVar) {
        aVar.getClass();
        if (!z16) {
            jm3.u uVar = cVar.f384304n;
            int i16 = uVar.f281348b;
            Context context = uVar.f281349c;
            uVar.f281347a.setImageDrawable(gk.e(context, i16, context.getResources().getColor(R.color.FG_0)));
            return;
        }
        jm3.u uVar2 = cVar.f384304n;
        MMAnimateView mMAnimateView = uVar2.f281347a;
        if (mMAnimateView.r()) {
            return;
        }
        cm3.i iVar = uVar2.f281350d;
        if ((iVar == null || iVar.j()) ? false : true) {
            mMAnimateView.setImageFilePath(tl3.f0.f(true));
            mMAnimateView.x();
        }
    }
}
