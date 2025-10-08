package c72;

import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.qe0;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f20020d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20021e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(h0 h0Var, int i16) {
        super(1);
        this.f20020d = h0Var;
        this.f20021e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        boolean z16;
        LinkedList linkedList;
        ve0 ve0Var;
        LinkedList linkedList2;
        ve0 ve0Var2;
        LinkedList linkedList3;
        LinkedList linkedList4;
        e80.c2 status = (e80.c2) obj;
        kotlin.jvm.internal.o.g(status, "status");
        h0 h0Var = this.f20020d;
        String str = h0Var.f20064b;
        StringBuilder sb6 = new StringBuilder("StickerItemBehaviorStatus: ");
        sb6.append(status);
        sb6.append(",stickerType:");
        int i16 = this.f20021e;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        boolean zB = kotlin.jvm.internal.o.b(status, e80.z1.f219725c);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x xVar = h0Var.f20063a;
        if (zB) {
            Bitmap bitmap = status.f219639a;
            if (bitmap != null) {
                bitmap.getByteCount();
            }
            Bitmap bitmap2 = status.f219639a;
            if (bitmap2 != null) {
                bitmap2.getWidth();
            }
            Bitmap bitmap3 = status.f219639a;
            if (bitmap3 != null) {
                bitmap3.getHeight();
            }
            qe0 qe0Var = status.f219640b;
            if (qe0Var != null && (linkedList4 = qe0Var.f408220d) != null) {
                linkedList4.size();
            }
            qe0 qe0Var2 = status.f219640b;
            if (qe0Var2 != null && (linkedList3 = qe0Var2.f408220d) != null) {
            }
            xVar.i4("TEXT_FINISH_EDITING_SUCCESS_RESULT", status.f219640b);
            View view = h0Var.f20066d;
            if (view == null) {
                z16 = false;
            } else {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                z16 = false;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerEditorWidget$launchStickerEditorContainer$5", "invoke", "(Lcom/tencent/mm/feature/recordvideo/api/StickerEditorItemBehaviorStatus;)Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerEditorWidget$launchStickerEditorContainer$5", "invoke", "(Lcom/tencent/mm/feature/recordvideo/api/StickerEditorItemBehaviorStatus;)Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            l2 l2VarY3 = xVar.Y3();
            qe0 qe0Var3 = xVar.f20178q;
            String str2 = (qe0Var3 == null || (linkedList2 = qe0Var3.f408220d) == null || (ve0Var2 = (ve0) ph5.n0.X(linkedList2)) == null) ? null : ve0Var2.f412439n;
            if (str2 == null || str2.length() == 0) {
                z16 = true;
            }
            l2VarY3.b("TEXT_FINISH_EDITING_SUCCESS_RESULT", !z16);
            ld2.u.p(h0Var.f20063a, null, null, new b0(h0Var, null), 3, null);
            Bitmap bitmap4 = status.f219639a;
            if (bitmap4 == null) {
                return null;
            }
            b2 b2VarV3 = xVar.V3();
            qe0 qe0Var4 = status.f219640b;
            b2VarV3.d("editor_confirm", bitmap4, (qe0Var4 == null || (linkedList = qe0Var4.f408220d) == null || (ve0Var = (ve0) ph5.n0.X(linkedList)) == null) ? 1.0f : ve0Var.f412437i);
        } else {
            ((f1) ((oh5.n) xVar.B).getValue()).a(i16, status);
        }
        return f0Var;
    }
}
