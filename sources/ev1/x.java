package ev1;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView;
import com.tencent.mm.plugin.emojicapture.ui.capture.MoreStickerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class x extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ EditorStickerView f224201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(EditorStickerView editorStickerView) {
        super(2);
        this.f224201d = editorStickerView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Window window;
        Window window2;
        int iIntValue = ((Number) obj).intValue();
        ou4.d info = (ou4.d) obj2;
        kotlin.jvm.internal.o.g(info, "info");
        EditorStickerView editorStickerView = this.f224201d;
        if (iIntValue >= 0 && iIntValue < editorStickerView.f93127g.getItemCount()) {
            if (kotlin.jvm.internal.o.b(info.f322550a, yu1.r.f439754r)) {
                EmojiCaptureReporter emojiCaptureReporter = editorStickerView.reporter;
                if (emojiCaptureReporter != null) {
                    emojiCaptureReporter.e(25);
                }
                if (editorStickerView.f93135r == null) {
                    editorStickerView.f93131n.b();
                    editorStickerView.f93135r = new o9.i(editorStickerView.getContext(), 0);
                    Context context = editorStickerView.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    MoreStickerView moreStickerView = new MoreStickerView(context, null);
                    editorStickerView.f93134q = moreStickerView;
                    moreStickerView.setReporter(editorStickerView.reporter);
                    MoreStickerView moreStickerView2 = editorStickerView.f93134q;
                    if (moreStickerView2 != null) {
                        moreStickerView2.setBackgroundResource(R.drawable.emoji_capture_sticker_panel_bg);
                    }
                    float dimension = editorStickerView.getResources().getDimension(R.dimen.vd) + editorStickerView.getResources().getDimension(R.dimen.a7u) + editorStickerView.getResources().getDimension(R.dimen.vf);
                    ViewParent parent = editorStickerView.getParent();
                    kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, ((ViewGroup) parent).getHeight() - ((int) dimension));
                    o9.i iVar = editorStickerView.f93135r;
                    if (iVar != null) {
                        MoreStickerView moreStickerView3 = editorStickerView.f93134q;
                        kotlin.jvm.internal.o.d(moreStickerView3);
                        iVar.setContentView(moreStickerView3, marginLayoutParams);
                    }
                    o9.i iVar2 = editorStickerView.f93135r;
                    if (iVar2 != null && (window2 = iVar2.getWindow()) != null) {
                        window2.clearFlags(2);
                    }
                    o9.i iVar3 = editorStickerView.f93135r;
                    if (iVar3 != null && (window = iVar3.getWindow()) != null) {
                        window.addFlags(1024);
                    }
                    o9.i iVar4 = editorStickerView.f93135r;
                    if (iVar4 != null) {
                        iVar4.setOnDismissListener(new g0(editorStickerView));
                    }
                    MoreStickerView moreStickerView4 = editorStickerView.f93134q;
                    yu1.c dataCallback = moreStickerView4 != null ? moreStickerView4.getDataCallback() : null;
                    yu1.a aVar = editorStickerView.f93133p;
                    aVar.f439718a = dataCallback;
                    if (dataCallback != null) {
                        dataCallback.b(aVar.f439719b);
                    }
                    if (dataCallback != null) {
                        dataCallback.c(0, aVar.f439719b.size());
                    }
                    MoreStickerView moreStickerView5 = editorStickerView.f93134q;
                    if (moreStickerView5 != null) {
                        moreStickerView5.setSelectionCallback(new h0(editorStickerView));
                    }
                    MoreStickerView moreStickerView6 = editorStickerView.f93134q;
                    if (moreStickerView6 != null) {
                        moreStickerView6.setCloseCallback(new i0(editorStickerView));
                    }
                    MoreStickerView moreStickerView7 = editorStickerView.f93134q;
                    if (moreStickerView7 != null) {
                        moreStickerView7.setLoadMoreCallback(new j0(editorStickerView));
                    }
                }
                o9.i iVar5 = editorStickerView.f93135r;
                if (iVar5 != null) {
                    iVar5.show();
                }
                MoreStickerView moreStickerView8 = editorStickerView.f93134q;
                if (moreStickerView8 != null) {
                    moreStickerView8.A();
                }
                MoreStickerView moreStickerView9 = editorStickerView.f93134q;
                if (moreStickerView9 != null) {
                    if (!kotlin.jvm.internal.o.b(moreStickerView9.B, editorStickerView.f93137t)) {
                        dv1.f fVar = moreStickerView9.f93143y;
                        int i16 = fVar.f216476e;
                        if (i16 != -1) {
                            fVar.notifyItemChanged(i16);
                            fVar.f216476e = -1;
                            fVar.notifyItemChanged(-1);
                        }
                        di5.l lVar = moreStickerView9.selectionCallback;
                        if (lVar != null) {
                            lVar.invoke(null);
                        }
                    }
                }
            } else {
                RecyclerView recyclerView = editorStickerView.f93126f;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList);
                ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/EditorStickerView$2", "invoke", "(ILcom/tencent/mm/sticker/LensItem;)V", "Undefined", "smoothScrollToPosition", "(I)V");
                recyclerView.b1(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/emojicapture/ui/capture/EditorStickerView$2", "invoke", "(ILcom/tencent/mm/sticker/LensItem;)V", "Undefined", "smoothScrollToPosition", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
