package g24;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.CommentAvatarImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;

/* loaded from: classes4.dex */
public final class c0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final int f235241d;

    /* renamed from: e, reason: collision with root package name */
    public final CommentAvatarImageView f235242e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f235243f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f235244g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(f0 f0Var, View itemView, int i16, int i17, kotlin.jvm.internal.i iVar) {
        super(itemView);
        i16 = (i17 & 2) != 0 ? lk.a(a3.f181960a, 4) : i16;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f235244g = f0Var;
        this.f235241d = i16;
        View viewFindViewById = itemView.findViewById(R.id.f43357np0);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f235242e = (CommentAvatarImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.f43359np2);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f235243f = (TextView) viewFindViewById2;
    }
}
