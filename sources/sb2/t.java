package sb2;

import android.view.View;
import com.tencent.mm.api.IEmojiInfo;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class t implements mq.b {

    /* renamed from: a */
    public final /* synthetic */ IEmojiInfo f354585a;

    /* renamed from: b */
    public final /* synthetic */ View f354586b;

    /* renamed from: c */
    public final /* synthetic */ u f354587c;

    /* renamed from: d */
    public final /* synthetic */ View f354588d;

    /* renamed from: e */
    public final /* synthetic */ View f354589e;

    /* renamed from: f */
    public final /* synthetic */ View f354590f;

    public t(IEmojiInfo iEmojiInfo, View view, u uVar, View view2, View view3, View view4) {
        this.f354585a = iEmojiInfo;
        this.f354586b = view;
        this.f354587c = uVar;
        this.f354588d = view2;
        this.f354589e = view3;
        this.f354590f = view4;
    }

    @Override // mq.b
    public void a(int i16) {
        IEmojiInfo iEmojiInfo = this.f354585a;
        boolean zH0 = iEmojiInfo.H0();
        u uVar = this.f354587c;
        if (zH0 || i16 == 1) {
            View view = this.f354586b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            String str = uVar.f354597i;
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(i16);
            String md52 = iEmojiInfo.getMd5();
            objArr[1] = md52 != null ? md52 : "";
            com.tencent.mm.sdk.platformtools.m2.j(str, "emojiStatus %d md5 %s", objArr);
            return;
        }
        if (i16 == 0) {
            View view2 = this.f354586b;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f354588d;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f354589e;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = this.f354590f;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            String str2 = uVar.f354597i;
            Object[] objArr2 = new Object[2];
            objArr2[0] = Integer.valueOf(i16);
            String md53 = iEmojiInfo.getMd5();
            objArr2[1] = md53 != null ? md53 : "";
            com.tencent.mm.sdk.platformtools.m2.j(str2, "emojiStatus %d md5 %s", objArr2);
            return;
        }
        if (i16 != -1) {
            if (iEmojiInfo.H0()) {
                return;
            }
            String str3 = uVar.f354597i;
            Object[] objArr3 = new Object[2];
            objArr3[0] = Integer.valueOf(i16);
            String md54 = iEmojiInfo.getMd5();
            objArr3[1] = md54 != null ? md54 : "";
            com.tencent.mm.sdk.platformtools.m2.j(str3, "emojiStatus %d md5 %s not Exist", objArr3);
            return;
        }
        View view6 = this.f354586b;
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view7 = this.f354588d;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view8 = this.f354589e;
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(0);
        Collections.reverse(arrayList8);
        ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view9 = this.f354590f;
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(0);
        Collections.reverse(arrayList9);
        ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
        ie0.a.f(view9, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemBaseEmoji$loadEmoji$2", "onStatus", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String str4 = uVar.f354597i;
        Object[] objArr4 = new Object[2];
        objArr4[0] = Integer.valueOf(i16);
        String md55 = iEmojiInfo.getMd5();
        objArr4[1] = md55 != null ? md55 : "";
        com.tencent.mm.sdk.platformtools.m2.j(str4, "emojiStatus %d md5 %s", objArr4);
    }
}
