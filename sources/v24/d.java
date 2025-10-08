package v24;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.NewFriendAssistActionStruct;
import gl.d4;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f377926d;

    public d(n nVar, m mVar) {
        this.f377926d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f377926d;
        mVar.f377953i.setSingleLine(false);
        mVar.f377954j.setVisibility(8);
        NewFriendAssistActionStruct newFriendAssistActionStruct = new NewFriendAssistActionStruct();
        newFriendAssistActionStruct.f56767d = mVar.f377956l.getVisibility() == 0 ? 1L : 2L;
        int[] iArr = mVar.f377959o;
        newFriendAssistActionStruct.f56768e = iArr[0];
        newFriendAssistActionStruct.f56769f = iArr[1];
        newFriendAssistActionStruct.f56770g = iArr[2];
        newFriendAssistActionStruct.f56771h = 5L;
        newFriendAssistActionStruct.f56772i = newFriendAssistActionStruct.b(d4.COL_USERNAME, mVar.f377960p, true);
        newFriendAssistActionStruct.k();
        newFriendAssistActionStruct.o();
        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
