package fo2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import fk2.m5;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import pp2.k9;
import wq4.q04;

/* loaded from: classes2.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderImageBanner f232339d;

    /* renamed from: e */
    public final /* synthetic */ int f232340e;

    /* renamed from: f */
    public final /* synthetic */ boolean f232341f;

    /* renamed from: g */
    public final /* synthetic */ LinkedList f232342g;

    public h(FinderImageBanner finderImageBanner, int i16, boolean z16, LinkedList linkedList) {
        this.f232339d = finderImageBanner;
        this.f232340e = i16;
        this.f232341f = z16;
        this.f232342g = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jz jzVar;
        FinderImageBanner finderImageBanner = this.f232339d;
        Context context = finderImageBanner.getContext();
        o.f(context, "getContext(...)");
        if (context instanceof MMFragmentActivity) {
            jzVar = (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class);
        } else {
            jzVar = null;
        }
        if (jzVar != null) {
            int i16 = this.f232340e;
            boolean z16 = this.f232341f;
            LinkedList linkedList = this.f232342g;
            BaseFinderFeed finderFeed = finderImageBanner.getFinderFeed();
            if (finderFeed != null) {
                q04 q04Var = finderFeed.getFeedObject().getMediaList().get(i16);
                o.f(q04Var, "get(...)");
                q04 q04Var2 = q04Var;
                h42.c cVarO0 = k9.O0(jzVar, 0, 1, null);
                long id6 = finderFeed.getFeedObject().getId();
                String objectNonceId = finderFeed.getFeedObject().getObjectNonceId();
                LinkedList linkedList2 = new LinkedList(finderFeed.getFeedObject().getMediaList());
                o.g(objectNonceId, "objectNonceId");
                m5 m5Var = new m5(id6, q04Var2, objectNonceId, i16, linkedList2, finderFeed, z16, linkedList);
                if (cVarO0 != null) {
                    cVarO0.b(m5Var);
                }
            }
        }
    }
}
