package xz4;

import android.content.Context;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingFileMvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingImgMvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingUrlMvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingVideoMvvmView;
import zw0.n;
import zw0.o;

/* loaded from: classes7.dex */
public final class a implements n, o {
    public MvvmView b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new ChattingUrlMvvmView(context, null, 0, 6, null);
    }

    public MvvmView f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new ChattingFileMvvmView(context, null, 0, 6, null);
    }

    public MvvmView l(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new ChattingImgMvvmView(context, null, 0, 6, null);
    }

    public MvvmView n(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new ChattingVideoMvvmView(context, null, 0, 6, null);
    }
}
