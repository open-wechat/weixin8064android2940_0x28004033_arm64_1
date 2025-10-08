package i24;

import android.content.res.Resources;
import com.tencent.mm.plugin.story.ui.view.StoryMsgListView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgView f266483d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(StoryMsgView storyMsgView) {
        super(2);
        this.f266483d = storyMsgView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        List arrayList;
        List arrayList2;
        ArrayList arrayList3;
        LinkedList linkedList;
        LinkedList linkedList2;
        String content = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(content, "content");
        int i16 = StoryMsgView.H;
        StoryMsgView storyMsgView = this.f266483d;
        storyMsgView.getClass();
        if (zBooleanValue) {
            storyMsgView.f162138x.remove(storyMsgView.f162134t);
            storyMsgView.f162139y = null;
            x14.a aVarH = x14.l.f419421d.h(storyMsgView.f162137w, content, storyMsgView.f162134t, storyMsgView.getSessionId(), storyMsgView.f162135u, storyMsgView.f162136v);
            z14.a aVar = storyMsgView.f162131q;
            if (aVar != null && (linkedList2 = aVar.f441062h) != null) {
                linkedList2.add(aVarH);
            }
            z14.a aVar2 = storyMsgView.f162131q;
            if (aVar2 != null && (linkedList = aVar2.f441061g) != null) {
                linkedList.add(aVarH);
            }
            g24.a0 a0Var = storyMsgView.f162129o;
            if (a0Var != null && (arrayList3 = a0Var.f235228f) != null) {
                arrayList3.add(aVarH);
            }
            boolean z16 = storyMsgView.f162132r;
            ArrayList arrayList4 = storyMsgView.f162130p;
            if (z16) {
                StoryMsgListView storyMsgListView = (StoryMsgListView) arrayList4.get(1);
                z14.a aVar3 = storyMsgView.f162131q;
                if (aVar3 == null || (arrayList2 = aVar3.f441062h) == null) {
                    arrayList2 = new ArrayList();
                }
                storyMsgListView.c(arrayList2);
            } else {
                StoryMsgListView storyMsgListView2 = (StoryMsgListView) arrayList4.get(0);
                z14.a aVar4 = storyMsgView.f162131q;
                if (aVar4 == null || (arrayList = aVar4.f441062h) == null) {
                    arrayList = new ArrayList();
                }
                storyMsgListView2.c(arrayList);
            }
        }
        if (storyMsgView.f162132r) {
            storyMsgView.getCommentInputView().setVisibility(8);
            z14.a aVar5 = storyMsgView.f162131q;
            if (aVar5 != null) {
                storyMsgView.f162128n.e(aVar5);
            }
        }
        storyMsgView.f162136v = 0;
        return oh5.f0.f319900a;
    }
}
