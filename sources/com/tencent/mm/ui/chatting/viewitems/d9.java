package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class d9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f190788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f190789e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j9 f190790f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f190791g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f190792h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9(Bitmap bitmap, ImageView imageView, j9 j9Var, View view, String str) {
        super(0);
        this.f190788d = bitmap;
        this.f190789e = imageView;
        this.f190790f = j9Var;
        this.f190791g = view;
        this.f190792h = str;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f190789e;
        Bitmap bitmap = this.f190788d;
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
            boolean z16 = this.f190790f.f191562b;
            View view = this.f190791g;
            if (z16) {
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindow$FinderShopWindowDelegate$fillProductImg$1$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindow$FinderShopWindowDelegate$fillProductImg$1$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else if (view != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindow$FinderShopWindowDelegate$fillProductImg$1$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderShopWindow$FinderShopWindowDelegate$fillProductImg$1$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            imageView.setVisibility(4);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFinderShopWindow", "load url " + this.f190792h + " get null", null);
        }
        return oh5.f0.f319900a;
    }
}
