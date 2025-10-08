package rs2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class w extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ x f349168b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, u uVar) {
        super(xVar);
        this.f349168b = xVar;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        e3.a(this.f349168b.f349178q, ((v) eVar).f349164a);
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bc0, viewGroup, false);
        v vVar = this.f349168b.f349180s;
        vVar.f349164a = (TextView) viewInflate.findViewById(R.id.cut);
        viewInflate.setTag(vVar);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        Intent intent = new Intent();
        intent.putExtra("query_phrase_list", x8.P1(this.f349168b.f283907e.f233101c));
        intent.putExtra("go_to_chatroom_direct", true);
        intent.putExtra("scene_from", 3);
        oq4.l.u(context, ".ui.transmit.MMCreateChatroomUI", intent, null);
        return true;
    }
}
