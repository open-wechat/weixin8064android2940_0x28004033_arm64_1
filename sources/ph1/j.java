package ph1;

import com.tencent.mm.plugin.backup.roambackup.ui.component.BackedUpConversationAdapter;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes7.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackedUpConversationAdapter f327215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f327216e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f327217f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(BackedUpConversationAdapter backedUpConversationAdapter, List list, CountDownLatch countDownLatch) {
        super(1);
        this.f327215d = backedUpConversationAdapter;
        this.f327216e = list;
        this.f327217f = countDownLatch;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f327215d.setupData(this.f327216e, (com.tencent.wechat.aff.affroam.f) obj);
        this.f327217f.countDown();
        return oh5.f0.f319900a;
    }
}
