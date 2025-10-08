package i22;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import wq4.jb2;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f266305e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC, AppCompatActivity appCompatActivity) {
        super(0);
        this.f266304d = finderMusicTopicHeaderUIC;
        this.f266305e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f266304d;
        vr2 vr2Var = (vr2) finderMusicTopicHeaderUIC.f11289d;
        return new h22.g(vr2Var != null ? (jb2) vr2Var.getCustom(19) : null, this.f266305e, 0L, finderMusicTopicHeaderUIC.f96059r, 4, null);
    }
}
