package in;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rz4.a f271149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f271150e;

    public f0(rz4.a aVar, Context context) {
        this.f271149d = aVar;
        this.f271150e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatting/viewfactory/ChattingVideoView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        rz4.a aVar = this.f271149d;
        long j16 = aVar.getLong(aVar.f25376d + 0);
        Context context = this.f271150e;
        if (j16 > 0) {
            intent.setClassName(context, "com.tencent.mm.ui.chatting.gallery.ImageGalleryUI");
            intent.putExtra("img_gallery_msg_id", aVar.getLong(aVar.f25376d + 0));
            intent.putExtra("img_gallery_talker", aVar.getString(aVar.f25376d + 1));
            intent.putExtra("img_gallery_chatroom_name", aVar.getString(aVar.f25376d + 1));
            intent.putExtra("img_preview_only", true);
        } else {
            intent.setClassName(context, "com.tencent.mm.ui.tools.ShowVideoUI");
            intent.putExtra("KEY_PATH", aVar.k());
            intent.putExtra("KEY_THUMB_PATH", aVar.getThumbPath());
            intent.putExtra("KEY_VIDEO_DURATION", aVar.getVideoDuration());
        }
        Context context2 = this.f271150e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/chatting/viewfactory/ChattingVideoView$onUpdateViewModel$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context2, "com/tencent/mm/chatting/viewfactory/ChattingVideoView$onUpdateViewModel$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        tw4.f.h(context);
        ie0.a.h(this, "com/tencent/mm/chatting/viewfactory/ChattingVideoView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
