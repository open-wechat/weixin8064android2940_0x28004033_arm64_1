package p05;

import android.view.ContextMenu;
import android.view.View;
import android.widget.AdapterView;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import cu0.a0;
import tw4.t4;
import wq4.ji;

/* loaded from: classes7.dex */
public class g implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public t4 f323596d;

    /* renamed from: e, reason: collision with root package name */
    public o55.r f323597e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f323598f = false;

    /* renamed from: g, reason: collision with root package name */
    public r3 f323599g;

    /* renamed from: h, reason: collision with root package name */
    public cu0.b f323600h;

    /* renamed from: i, reason: collision with root package name */
    public String f323601i;

    /* renamed from: m, reason: collision with root package name */
    public long f323602m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ i f323603n;

    public g(i iVar, a aVar) {
        this.f323603n = iVar;
    }

    public static void a(g gVar, boolean z16, int i16) {
        gVar.getClass();
        cu0.h hVarG0 = x2.ya().G0(gVar.f323602m);
        if (cu0.r.o(hVarG0.field_bizChatServId)) {
            if (z16) {
                hVarG0.field_bitFlag |= i16;
            } else {
                hVarG0.field_bitFlag &= ~i16;
            }
            m2.j("BizChatConversationPresenter", "dealSetMute:bitFlag %s", Integer.valueOf(hVarG0.field_bitFlag));
            x2.ya().d1(hVarG0);
        } else {
            a0 a0VarX0 = x2.Ba().x0(hVarG0.field_bizChatServId);
            if (a0VarX0 == null) {
                return;
            }
            if (z16) {
                a0VarX0.field_bitFlag |= i16;
            } else {
                a0VarX0.field_bitFlag &= ~i16;
            }
            x2.Ba().R0(a0VarX0);
            hVarG0.field_bitFlag = a0VarX0.field_bitFlag;
            x2.ya().d1(hVarG0);
        }
        ji jiVar = new ji();
        jiVar.f402388d = hVarG0.field_bizChatServId;
        jiVar.f402393i = hVarG0.field_bitFlag;
        x2.ma().m(hVarG0.field_brandUserName, jiVar, new b(gVar));
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        if (this.f323600h.field_unReadCount <= 0) {
            contextMenu.add(adapterContextMenuInfo.position, 1, 1, R.string.gqe);
        } else {
            contextMenu.add(adapterContextMenuInfo.position, 2, 1, R.string.gqc);
        }
        if (x2.Fa().r1(this.f323600h)) {
            contextMenu.add(adapterContextMenuInfo.position, 3, 2, R.string.gqf);
        } else {
            contextMenu.add(adapterContextMenuInfo.position, 3, 2, R.string.gqd);
        }
        contextMenu.add(adapterContextMenuInfo.position, 0, 3, R.string.gqi);
    }
}
