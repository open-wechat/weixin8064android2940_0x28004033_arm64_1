package nq;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import kotlin.Metadata;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lnq/b;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class b implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        SimilarEmojiQueryModel similarEmojiQueryModel = bundle != null ? (SimilarEmojiQueryModel) bundle.getParcelable("model") : null;
        if (similarEmojiQueryModel != null) {
            l.d(h2.f293122d, p1.f293216c, null, new a(similarEmojiQueryModel, new Bundle(), rVar, null), 2, null);
        } else if (rVar != null) {
            rVar.a(null);
        }
    }
}
