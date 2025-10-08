package com.tencent.mm.ui.chatting.mvvm;

import androidx.lifecycle.y;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pb3.n0;
import py4.c;
import qb3.f;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012$\u0010\u0006\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000e\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/ui/chatting/mvvm/MvvmChatList;", "Lcom/tencent/mm/plugin/mvvmlist/MvvmList;", "Lpy4/c;", "Lqb3/f;", "Lqb3/c;", "Lqb3/d;", "dataSource", "Lpb3/n0;", "config", "Lnx4/c;", "chattingContext", "Landroidx/lifecycle/y;", "lifecycleOwner", "<init>", "(Lqb3/f;Lpb3/n0;Lnx4/c;Landroidx/lifecycle/y;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class MvvmChatList extends MvvmList<c> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvvmChatList(f dataSource, n0 config, nx4.c chattingContext, y lifecycleOwner) {
        super(dataSource, config, lifecycleOwner, null, null, 24, null);
        o.g(dataSource, "dataSource");
        o.g(config, "config");
        o.g(chattingContext, "chattingContext");
        o.g(lifecycleOwner, "lifecycleOwner");
    }

    @Override // com.tencent.mm.plugin.mvvmlist.MvvmList
    public String c() {
        return "MicroMsg.MvvmChatList";
    }
}
