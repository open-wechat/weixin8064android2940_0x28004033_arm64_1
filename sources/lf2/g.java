package lf2;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import q52.i;
import wq4.p94;

/* loaded from: classes2.dex */
public final class g extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ f f298049d;

    /* renamed from: e */
    public final /* synthetic */ p94 f298050e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f298051f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar, p94 p94Var, BaseFinderFeed baseFinderFeed) {
        super(1);
        this.f298049d = fVar;
        this.f298050e = p94Var;
        this.f298051f = baseFinderFeed;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        boolean z16;
        MMActivity f115726d;
        String it = (String) obj;
        o.g(it, "it");
        nf2.q qVar = (nf2.q) this.f298049d;
        qVar.getClass();
        p94 user = this.f298050e;
        o.g(user, "user");
        BaseFinderFeed item = this.f298051f;
        o.g(item, "item");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + i.f333220a, null);
            z16 = true;
        }
        i.f333220a = jCurrentTimeMillis;
        if (!z16) {
            String string = user.getString(3);
            if (string == null || string.length() == 0) {
                Intent intent = new Intent();
                intent.putExtra("Nickname", user.getString(0));
                intent.putExtra("FeedId", item.getFeedObject().getId());
                intent.putExtra("memberProviderUsername", qVar.f310878g);
                intent.putExtra("showInteraction", true);
                intent.putExtra("Username", user.getString(1));
                if (user.getInteger(2) == 2) {
                    intent.putExtra("V5UserName", user.getString(1));
                }
                com.tencent.mm.plugin.finder.member.question.c cVar = qVar.f310876e;
                if (cVar != null && (f115726d = cVar.getF115726d()) != null) {
                    m mVarC = n0.c(j0.class);
                    o.f(mVarC, "getService(...)");
                    j0.Gh((j0) mVarC, f115726d, null, intent, 9, null, 16, null);
                }
            } else {
                AppCompatActivity appCompatActivity = qVar.f310877f;
                if (appCompatActivity != null) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("finder_username", user.getString(3));
                    fz.e(jz.f126821y1, appCompatActivity, intent2, item.getFeedObject().getId(), null, 0, 5, false, 0, 192, null);
                    ((j0) n0.c(j0.class)).pe(appCompatActivity, intent2);
                }
            }
        }
        return f0.f319900a;
    }
}
