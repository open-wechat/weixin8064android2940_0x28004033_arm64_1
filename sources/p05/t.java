package p05;

import android.view.ContextMenu;
import android.view.View;
import android.widget.AdapterView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import nt0.n8;
import tw4.t4;
import x90.x;

/* loaded from: classes7.dex */
public class t implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public o55.r f323631d;

    /* renamed from: e */
    public t4 f323632e;

    /* renamed from: f */
    public String f323633f = "";

    /* renamed from: g */
    public final /* synthetic */ u f323634g;

    public t(u uVar) {
        this.f323634g = uVar;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        d3 d3VarN = ((o3) n8.b().r()).n(this.f323633f, true);
        if (d3VarN == null) {
            m2.e("EnterpriseConversationPresenter", "onCreateContextMenu, contact is null, talker = " + this.f323633f, null);
            return;
        }
        String strL2 = d3VarN.l2();
        boolean zEndsWith = strL2.toLowerCase().endsWith("@chatroom");
        u uVar = this.f323634g;
        if (zEndsWith && x8.K0(d3VarN.S0())) {
            strL2 = uVar.f323635d.getString(R.string.b5v);
        }
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        x xVar = (x) n0.c(x.class);
        BaseConversationUI baseConversationUI = uVar.f323635d;
        ((w90.e) xVar).getClass();
        contextMenu.setHeaderTitle(a0.i(baseConversationUI, strL2));
        if (d3VarN.z2()) {
            contextMenu.add(adapterContextMenuInfo.position, 3, 0, R.string.gqf);
        } else {
            contextMenu.add(adapterContextMenuInfo.position, 3, 0, R.string.c1m);
        }
        contextMenu.add(adapterContextMenuInfo.position, 2, 1, R.string.c1f);
        contextMenu.add(adapterContextMenuInfo.position, 1, 2, R.string.gqi);
    }
}
