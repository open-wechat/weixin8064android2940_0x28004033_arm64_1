package rk2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.search.FinderMixSearchPresenter;
import com.tencent.mm.plugin.finder.search.ui.FinderMixSearchFeedFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import d05.u;
import java.util.List;
import kotlin.jvm.internal.q;
import md2.j4;
import oh5.f0;
import org.json.JSONException;
import pp2.qa;
import yc2.h0;
import yc2.u1;

/* loaded from: classes2.dex */
public final class b extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMixSearchFeedFragment f346750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f346751e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f346752f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h3 f346753g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FinderMixSearchFeedFragment finderMixSearchFeedFragment, BaseFinderFeed baseFinderFeed, int i16, h3 h3Var) {
        super(1);
        this.f346750d = finderMixSearchFeedFragment;
        this.f346751e = baseFinderFeed;
        this.f346752f = i16;
        this.f346753g = h3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        ((Number) obj).intValue();
        FinderMixSearchFeedFragment finderMixSearchFeedFragment = this.f346750d;
        Context context = finderMixSearchFeedFragment.getContext();
        if (context != null) {
            u uVar = u.f207372a;
            String strValueOf = String.valueOf(((jz) uVar.b(context).a(jz.class)).f126832o);
            String strValueOf2 = String.valueOf(((jz) uVar.b(context).a(jz.class)).f126830m);
            String str = ((jz) uVar.b(context).a(jz.class)).f126838r;
            String str2 = str == null ? "" : str;
            String str3 = ((jz) uVar.b(context).a(jz.class)).f126838r;
            if (str3 == null) {
                str3 = "";
            }
            j4 j4Var = j4.f304079a;
            BaseFinderFeed baseFinderFeed = this.f346751e;
            boolean zC = j4Var.C(baseFinderFeed);
            FinderMixSearchPresenter finderMixSearchPresenter = finderMixSearchFeedFragment.f118486u;
            if (zC) {
                bv4.m mVarC = n0.c(qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((h0) ((qa) mVarC)).ob(baseFinderFeed, this.f346752f, u1.f434591n, strValueOf2, str2, str3, "");
                Intent intent = new Intent();
                intent.putExtra("key_context_id", strValueOf);
                intent.putExtra("key_from_comment_scene", strValueOf2);
                intent.putExtra("key_click_tab_context_id", str2);
                intent.putExtra("key_click_sub_tab_context_id", str3);
                if (finderMixSearchPresenter != null) {
                    finderMixSearchPresenter.f(baseFinderFeed, intent, finderMixSearchFeedFragment.f118487v);
                }
            } else {
                int i16 = finderMixSearchFeedFragment.f121580p;
                if (i16 == -1) {
                    i16 = 0;
                }
                if (finderMixSearchPresenter != null) {
                    List list = finderMixSearchFeedFragment.f118487v;
                    View itemView = this.f346753g.itemView;
                    kotlin.jvm.internal.o.f(itemView, "itemView");
                    finderMixSearchPresenter.n(baseFinderFeed, list, i16, itemView);
                }
            }
        }
        return f0.f319900a;
    }
}
