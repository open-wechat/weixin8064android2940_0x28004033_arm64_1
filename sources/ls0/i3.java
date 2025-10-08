package ls0;

import android.os.Handler;
import android.os.Looper;
import com.tencent.maas.MJMaasCore;
import com.tencent.maas.model.MJModelInfo;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f299684d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(Map map, Continuation continuation) {
        super(2, continuation);
        this.f299684d = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i3(this.f299684d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "new movie session on thread: " + Thread.currentThread().getName(), null);
        MJMaasCore mJMaasCoreQ = g5.f299614a.q();
        Handler handler = new Handler(Looper.getMainLooper());
        List<String> listI = ph5.c0.i("MODEL_FACE_DETECT", "MODEL_FACE_ALIGNMENT", "MODEL_VIDEO_CLIPPING_FEATURE", "MODEL_EXPRESSION_HIGHLIGHT", "MODEL_AUDIO_CNN", "MODEL_VIDEO_CLASSIFICATION", "MODEL_VIDEO_IMG_CLASSIFICATION", "MODEL_VIDEO_IMG_FEAT", "MODEL_VIDEO_HIGHLIGHT", "MODEL_PORTRAITSEGMENT", "MODEL_AUDIO_PREPARE", "MODEL_AUDIO_TASK_AUDIO_FEAT", "MODEL_AUDIO_TASK_FUSION", "MODEL_AUDIO_TASK_IMAGE_FEAT", "MODEL_VIDEO_BGM_FEATURE");
        LinkedList linkedList = new LinkedList();
        for (String str : listI) {
            wm4.a3 a3Var = wm4.a3.f393682a;
            String strF = a3Var.f(str);
            if (strF != null) {
                linkedList.add(new MJModelInfo(str, strF, a3Var.g(str)));
            }
        }
        return mJMaasCoreQ.k(handler, linkedList, this.f299684d);
    }
}
