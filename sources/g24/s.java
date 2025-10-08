package g24;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.CommentAvatarImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;

/* loaded from: classes4.dex */
public final class s extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final int f235280d;

    /* renamed from: e, reason: collision with root package name */
    public final CommentAvatarImageView f235281e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f235282f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f235283g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f235284h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar, View itemView, int i16, int i17, kotlin.jvm.internal.i iVar) {
        super(itemView);
        i16 = (i17 & 2) != 0 ? lk.a(a3.f181960a, 4) : i16;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f235284h = wVar;
        this.f235280d = i16;
        View viewFindViewById = itemView.findViewById(R.id.f43361np4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f235281e = (CommentAvatarImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.np7);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f235282f = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.np6);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f235283g = (TextView) viewFindViewById3;
    }
}
