package i24;

import android.content.res.Resources;
import com.tencent.mm.plugin.story.ui.view.StoryMsgListView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public final class u1 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StoryMsgView f266467a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x14.a f266468b;

    public u1(StoryMsgView storyMsgView, x14.a aVar) {
        this.f266467a = storyMsgView;
        this.f266468b = aVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) throws Resources.NotFoundException, NoSuchAlgorithmException {
        Integer numValueOf;
        List arrayList;
        List arrayList2;
        ArrayList arrayList3;
        LinkedList linkedList;
        LinkedList linkedList2;
        int i16;
        if (z16) {
            int i17 = StoryMsgView.H;
            StoryMsgView storyMsgView = this.f266467a;
            storyMsgView.getClass();
            x14.l lVar = x14.l.f419421d;
            x14.a aVar = this.f266468b;
            lVar.e(aVar.f419400d, aVar.f419401e, storyMsgView.sessionId, aVar.f419398b);
            z14.a aVar2 = storyMsgView.f162131q;
            if (aVar2 == null || (linkedList2 = aVar2.f441062h) == null) {
                numValueOf = null;
            } else {
                Iterator it = linkedList2.iterator();
                int i18 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i18 = -1;
                        break;
                    }
                    x14.a aVar3 = (x14.a) it.next();
                    int i19 = aVar.f419401e;
                    if ((i19 == 0 || (i16 = aVar3.f419401e) == 0) ? x8.D0(aVar3.f419398b, aVar.f419398b) : i16 == i19) {
                        break;
                    } else {
                        i18++;
                    }
                }
                numValueOf = Integer.valueOf(i18);
            }
            if (numValueOf == null || numValueOf.intValue() == -1) {
                return;
            }
            z14.a aVar4 = storyMsgView.f162131q;
            if (aVar4 != null && (linkedList = aVar4.f441062h) != null) {
            }
            g24.a0 a0Var = storyMsgView.f162129o;
            if (a0Var != null && (arrayList3 = a0Var.f235228f) != null) {
            }
            boolean z17 = storyMsgView.f162132r;
            ArrayList arrayList4 = storyMsgView.f162130p;
            if (z17) {
                StoryMsgListView storyMsgListView = (StoryMsgListView) arrayList4.get(1);
                z14.a aVar5 = storyMsgView.f162131q;
                if (aVar5 == null || (arrayList2 = aVar5.f441062h) == null) {
                    arrayList2 = new ArrayList();
                }
                storyMsgListView.c(arrayList2);
            } else {
                StoryMsgListView storyMsgListView2 = (StoryMsgListView) arrayList4.get(0);
                z14.a aVar6 = storyMsgView.f162131q;
                if (aVar6 == null || (arrayList = aVar6.f441062h) == null) {
                    arrayList = new ArrayList();
                }
                storyMsgListView2.c(arrayList);
            }
            z14.a aVar7 = storyMsgView.f162131q;
            if (aVar7 != null) {
                storyMsgView.f162128n.e(aVar7);
            }
        }
    }
}
