package sa;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.iid.FirebaseInstanceId;

/* loaded from: classes11.dex */
public final /* synthetic */ class h implements ComponentFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final ComponentFactory f354141a = new h();

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        return new a((FirebaseInstanceId) componentContainer.get(FirebaseInstanceId.class));
    }
}
