package ta3;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.mv.ui.view.FTSSearchNoActionBarView;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMachineFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMyFavFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMyLikeFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMyPostFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabSearchFragment;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes10.dex */
public final class a implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f362845a;

    /* renamed from: b, reason: collision with root package name */
    public final RelativeLayout f362846b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f362847c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f362848d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f362849e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f362850f;

    public a(RelativeLayout relativeLayout, RecyclerView recyclerView, WeImageView weImageView, RelativeLayout relativeLayout2, LinearLayout linearLayout, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, RelativeLayout relativeLayout5, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, LinearLayout linearLayout4, TextView textView2, LinearLayout linearLayout5, TextView textView3, LinearLayout linearLayout6, TextView textView4, TextView textView5, MusicMvTabMachineFragment musicMvTabMachineFragment, MusicMvTabMyFavFragment musicMvTabMyFavFragment, MusicMvTabMyLikeFragment musicMvTabMyLikeFragment, MusicMvTabMyPostFragment musicMvTabMyPostFragment, MusicMvTabSearchFragment musicMvTabSearchFragment, WeImageView weImageView2, LinearLayout linearLayout7, FTSSearchNoActionBarView fTSSearchNoActionBarView, TabLayout tabLayout) {
        this.f362845a = relativeLayout;
        this.f362846b = relativeLayout5;
        this.f362847c = textView;
        this.f362848d = textView2;
        this.f362849e = textView3;
        this.f362850f = textView4;
    }

    @Override // q5.a
    public View h() {
        return this.f362845a;
    }
}
