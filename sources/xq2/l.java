package xq2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mega_video.MegaVideoFeedInfo;
import dz0.d2;
import dz0.pa;
import tw4.h4;

/* loaded from: classes2.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MegaVideoFeedInfo f427009d;

    /* renamed from: e */
    public final /* synthetic */ String f427010e;

    /* renamed from: f */
    public final /* synthetic */ p f427011f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(MegaVideoFeedInfo megaVideoFeedInfo, String str, p pVar) {
        super(0);
        this.f427009d = megaVideoFeedInfo;
        this.f427010e = str;
        this.f427011f = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderItem finderItemA = sq2.i.a(this.f427009d);
        if (finderItemA == null) {
            m2.s("MicroMsg.LVFinderPlugin", "shareFeedToUser :" + this.f427010e + " feed to finderItem is null", null);
        } else {
            Activity activity = this.f427011f.f427036f;
            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            if (appCompatActivity != null) {
                String str = this.f427010e;
                h4 h4Var = new h4(appCompatActivity, 0, 0);
                h4Var.f367670z = str;
                ((d2) ((pa) bv4.n0.c(pa.class))).Jc(appCompatActivity, str, h4Var, finderItemA, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
