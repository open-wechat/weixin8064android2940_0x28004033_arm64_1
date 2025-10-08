package tm;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.h6;
import com.tencent.mm.chatroom.ui.i6;
import com.tencent.mm.chatroom.ui.l6;
import com.tencent.mm.storage.e2;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a extends h6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ArrayList memberList, e2 e2Var, i6 i6Var) {
        super(memberList, e2Var, i6Var);
        o.g(memberList, "memberList");
    }

    @Override // com.tencent.mm.chatroom.ui.h6, androidx.recyclerview.widget.c2
    /* renamed from: v */
    public l6 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        o.g(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        o.f(context, "getContext(...)");
        View viewInflate = ad.b(viewGroup.getContext()).inflate(R.layout.dyy, viewGroup, false);
        o.f(viewInflate, "inflate(...)");
        return new l6(context, this.f61275e, viewInflate, this.f61276f);
    }
}
