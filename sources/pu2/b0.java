package pu2;

import androidx.lifecycle.j0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class b0 implements ip.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f330729a;

    public b0(j0 j0Var) {
        this.f330729a = j0Var;
    }

    @Override // ip.b
    public void a(String url, String save_path, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(save_path, "save_path");
        m2.j("GameChatRoom.ChatroomViewModel", "onTaskFinished url:%s, save_path:%s", url, save_path);
        this.f330729a.postValue(new oh5.l(Boolean.TRUE, save_path));
    }

    @Override // ip.b
    public void b(String url, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        m2.e("GameChatRoom.ChatroomViewModel", "onTaskFinished Failed url:%s, err_code:%s", url, Integer.valueOf(i16));
        this.f330729a.postValue(new oh5.l(Boolean.FALSE, null));
    }

    @Override // ip.b
    public void c(String url, long j16, long j17) {
        kotlin.jvm.internal.o.g(url, "url");
    }
}
