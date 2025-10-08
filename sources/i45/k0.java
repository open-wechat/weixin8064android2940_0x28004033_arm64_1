package i45;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import b35.i1;
import b35.l1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiPictureHalfScreenDialogFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.TipUseDuplicateGroupUI;
import com.tencent.mm.ui.widget.dialog.r3;
import d35.k4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f266914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f266915e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(s0 s0Var, List list) {
        super(1);
        this.f266914d = s0Var;
        this.f266915e = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List commonChatroomList = (List) obj;
        kotlin.jvm.internal.o.g(commonChatroomList, "commonChatroomList");
        s0 s0Var = this.f266914d;
        r3 r3Var = s0Var.f266941f;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        s0Var.f266941f = null;
        m2.j("MicroMsg.SelectContactCreateChatroomStrictDupUIC", "commonChatroomList: " + commonChatroomList, null);
        boolean zIsEmpty = commonChatroomList.isEmpty() ^ true;
        List list = this.f266915e;
        if (zIsEmpty) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
            Intent intent = new Intent();
            intent.putExtra("titile", s0Var.getActivity().getString(R.string.mdx));
            intent.putExtra("from_create_group_scene", s0Var.getActivity().getIntent().getIntExtra("from_create_group_scene", 0));
            d05.j0.a(intent, s0.class);
            d05.j0.a(intent, k4.class);
            d05.j0.a(intent, i1.class);
            ArrayList<String> arrayList2 = new ArrayList<>();
            arrayList2.addAll(commonChatroomList);
            m2.j("MicroMsg.SelectContactCreateChatroomStrictDupUIC", "tipDuplicateChatroom, chatroomNames: " + arrayList2, null);
            ArrayList<String> arrayList3 = new ArrayList<>();
            arrayList3.addAll(arrayList);
            intent.putStringArrayListExtra("list_attr", arrayList2);
            intent.putStringArrayListExtra("chatroommemberlist", arrayList3);
            AppCompatActivity activity = s0Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            intent.putExtra("create_group_session_id", ((l1) d05.z.f207384a.a(activity).a(l1.class)).I3());
            j15.c cVar = new j15.c();
            cVar.f276078a.f276079a = s0Var.getActivity();
            cVar.b(SayHiPictureHalfScreenDialogFragment.class);
            cVar.a(TipUseDuplicateGroupUI.class.getName());
            if (s0Var.getActivity().getIntent().getBooleanExtra("group_select_need_result", false)) {
                intent.putExtra("group_select_need_result", true);
                cVar.d(intent);
                cVar.g(0);
            } else {
                cVar.d(intent);
                cVar.f();
            }
        } else {
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                arrayList4.add((String) it5.next());
            }
            s0Var.I3(arrayList4);
        }
        return oh5.f0.f319900a;
    }
}
