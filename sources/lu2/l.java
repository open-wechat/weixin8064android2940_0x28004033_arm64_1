package lu2;

import android.content.Intent;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgImage;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgContent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class l extends x {

    /* renamed from: l1, reason: collision with root package name */
    public static final /* synthetic */ int f300669l1 = 0;
    public gu2.c Z;

    /* renamed from: p0, reason: collision with root package name */
    public ChatroomMsgImage f300670p0;

    /* renamed from: x0, reason: collision with root package name */
    public String f300671x0;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f300672y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(View itemView, int i16) {
        super(itemView, i16);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f300672y0 = true;
    }

    public final void B(ImageView imageView, String str) {
        this.f300671x0 = str;
        on0.l lVar = bu2.y.f18087a;
        Bitmap bitmapC = (Bitmap) lVar.i(str);
        if (bitmapC == null) {
            bitmapC = com.tencent.mm.graphics.e.c(str);
        }
        if (bitmapC == null || bitmapC.isRecycled()) {
            return;
        }
        lVar.put(str, bitmapC);
        imageView.setBackgroundDrawable(null);
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.k0.a(bitmapC, imageView);
        boolean z16 = ((double) bitmapC.getWidth()) >= ((double) bitmapC.getHeight()) * 2.5d;
        boolean z17 = ((double) bitmapC.getHeight()) >= ((double) bitmapC.getWidth()) * 2.5d;
        if (z16 || z17) {
            imageView.setScaleType(ImageView.ScaleType.CENTER);
        }
    }

    @Override // lu2.x
    public void j(ChatroomMsgPack chatroomMsgPack) {
        MsgContent msgContent;
        ChatroomMsgImage chatroomMsgImage;
        int i16;
        float f16;
        if (chatroomMsgPack == null || (msgContent = chatroomMsgPack.msg_content) == null || (chatroomMsgImage = msgContent.chatroom_image) == null) {
            return;
        }
        this.f300670p0 = chatroomMsgImage;
        int i17 = chatroomMsgImage.thumb_width;
        int i18 = chatroomMsgImage.thumb_height;
        String str = chatroomMsgImage.url;
        String str2 = chatroomMsgImage.aeskey;
        String str3 = chatroomMsgImage.f130293md5;
        gu2.c cVar = this.Z;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("binding");
            throw null;
        }
        ImageView chatroomContentIv = cVar.f256122b;
        kotlin.jvm.internal.o.f(chatroomContentIv, "chatroomContentIv");
        gu2.c cVar2 = this.Z;
        if (cVar2 == null) {
            kotlin.jvm.internal.o.o("binding");
            throw null;
        }
        if (x8.K0(str)) {
            return;
        }
        chatroomContentIv.setBackgroundResource(R.drawable.f37950lw);
        chatroomContentIv.setImageDrawable(null);
        float fG = is4.a.g(this.f300710g);
        if (i17 >= 160 || i18 >= 160) {
            float f17 = 160.0f / (i18 > i17 ? i18 : i17);
            i16 = (int) ((((int) (i17 * f17)) > 0 ? r2 : 120) * fG);
            f16 = (((int) (i18 * f17)) > 0 ? r3 : 75) * fG;
        } else {
            if (i17 <= 0) {
                i17 = 120;
            }
            i16 = (int) (i17 * fG * 1.25f);
            if (i18 <= 0) {
                i18 = 75;
            }
            f16 = i18 * fG * 1.25f;
        }
        int i19 = (int) f16;
        float f18 = 60 * fG;
        if (i16 < f18) {
            i16 = (int) f18;
        }
        if (i19 < f18) {
            i19 = (int) f18;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i16, i19);
        chatroomContentIv.setLayoutParams(layoutParams);
        LinearLayout linearLayout = cVar2.f256123c;
        if (linearLayout != null) {
            linearLayout.setLayoutParams(layoutParams);
        }
        String strM = bu2.y.m(str, true);
        if (!x8.K0(strM) && w6.k(strM)) {
            if (linearLayout != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(linearLayout, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemImgVH", "setBitmapToView", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                linearLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(linearLayout, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemImgVH", "setBitmapToView", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            kotlin.jvm.internal.o.d(strM);
            B(chatroomContentIv, strM);
            return;
        }
        nu2.c.a(true, str, str2, str3, new k(this, linearLayout, chatroomContentIv));
        if (!this.f300672y0 || linearLayout == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(linearLayout, arrayList2.toArray(), "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemImgVH", "setBitmapToView", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        linearLayout.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(linearLayout, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemImgVH", "setBitmapToView", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // lu2.x
    public View o(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f300710g).inflate(R.layout.beu, (ViewGroup) null, false);
        int i16 = R.id.bgo;
        ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.bgo);
        if (imageView != null) {
            i16 = R.id.ott;
            ProgressBar progressBar = (ProgressBar) q5.b.a(viewInflate, R.id.ott);
            if (progressBar != null) {
                i16 = R.id.otu;
                TextView textView = (TextView) q5.b.a(viewInflate, R.id.otu);
                if (textView != null) {
                    i16 = R.id.otv;
                    LinearLayout linearLayout = (LinearLayout) q5.b.a(viewInflate, R.id.otv);
                    if (linearLayout != null) {
                        FrameLayout frameLayout = (FrameLayout) viewInflate;
                        this.Z = new gu2.c(frameLayout, imageView, progressBar, textView, linearLayout);
                        kotlin.jvm.internal.o.f(frameLayout, "getRoot(...)");
                        return frameLayout;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // lu2.x
    public void v(View view) {
        ChatroomMsgImage chatroomMsgImage = this.f300670p0;
        if (chatroomMsgImage != null) {
            Intent intent = new Intent();
            intent.putExtra("img_aeskey", chatroomMsgImage.aeskey);
            intent.putExtra("img_url", chatroomMsgImage.url);
            intent.putExtra("img_md5", chatroomMsgImage.f130293md5);
            intent.putExtra("img_thumb", this.f300671x0);
            oq4.l.j(this.f300710g, "game", ".chatroom.ui.GameImagePreviewUI", intent, null);
        }
    }
}
